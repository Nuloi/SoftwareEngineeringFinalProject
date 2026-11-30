package rpg.battle;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

import rpg.api.BattleResult;
import rpg.api.BattleSystem;
import rpg.model.GameCharacter;
import rpg.model.Item;
import rpg.model.ItemType;
import rpg.model.Skill;
import rpg.model.SkillType;

public class TurnBattleSystem implements BattleSystem {
    private static final int ATTACK = 1;
    private static final int SKILL = 2;
    private static final int DEFEND = 3;
    private static final int ITEM = 4;

    private final Scanner scanner;
    private final Random random = new Random();
    private int command;
    private Skill selectedSkill;
    private Item selectedItem;
    private int buffAtk;

    public TurnBattleSystem() {
        this(new Scanner(System.in));
    }

    public TurnBattleSystem(Scanner scanner) {
        this.scanner = scanner;
    }

    @Override
    public BattleResult fight(GameCharacter player, GameCharacter monster) {
        buffAtk = 0;
        System.out.println("=== " + monster.getName() + " 등장! ===");
        while (true) {
            printStatus(player, monster);
            selectCommand(player);
            boolean playerFirst = player.getSpd() >= monster.getSpd();

            if (playerFirst) {
                playerAction(player, monster);
                if (monster.isDead()) return win(player, monster);
                monsterAction(monster, player);
            } else {
                monsterAction(monster, player);
                if (player.isDead()) return lose(player);
                playerAction(player, monster);
                if (monster.isDead()) return win(player, monster);
            }
            if (player.isDead()) return lose(player);
        }
    }

    private void printStatus(GameCharacter player, GameCharacter monster) {
        System.out.println();
        System.out.printf("[%s] Lv%d HP %d/%d  MP %d/%d%n", player.getName(), player.getLevel(),
                player.getHp(), player.getMaxHp(), player.getMp(), player.getMaxMp());
        System.out.printf("[%s] HP %d/%d%n", monster.getName(), monster.getHp(), monster.getMaxHp());
        System.out.println();
    }

    private void selectCommand(GameCharacter player) {
        while (true) {
            System.out.println("1. 공격  2. 스킬  3. 방어  4. 아이템");
            command = readInt();
            if (command == ATTACK || command == DEFEND) return;
            if (command == SKILL && selectSkill(player)) return;
            if (command == ITEM && selectItem(player)) return;
        }
    }

    private boolean selectSkill(GameCharacter player) {
        List<Skill> skills = player.getSkills();
        for (int i = 0; i < skills.size(); i++) {
            Skill skill = skills.get(i);
            System.out.printf("%d. %s (MP %d)%n", i + 1, skill.getName(), skill.getMpCost());
        }
        System.out.println("0. 뒤로");
        int choice = readInt();
        if (choice < 1 || choice > skills.size()) return false;

        selectedSkill = skills.get(choice - 1);
        if (player.getMp() < selectedSkill.getMpCost()) {
            System.out.println("MP가 부족하다!");
            return false;
        }
        return true;
    }

    private boolean selectItem(GameCharacter player) {
        List<Item> items = new ArrayList<>();
        for (Item item : player.getInventory()) {
            if (item.getType() == ItemType.CONSUMABLE && !items.contains(item)) items.add(item);
        }
        if (items.isEmpty()) {
            System.out.println("사용할 아이템이 없다!");
            return false;
        }

        for (int i = 0; i < items.size(); i++) {
            Item item = items.get(i);
            System.out.printf("%d. %s x%d%n", i + 1, item.getName(),
                    Collections.frequency(player.getInventory(), item));
        }
        System.out.println("0. 뒤로");
        int choice = readInt();
        if (choice < 1 || choice > items.size()) return false;

        selectedItem = items.get(choice - 1);
        return true;
    }

    private void playerAction(GameCharacter player, GameCharacter monster) {
        switch (command) {
            case ATTACK:
                System.out.print(player.getName() + "의 공격! ");
                attack(player.getAtk() + buffAtk, monster, false);
                break;
            case SKILL:
                useSkill(player, monster);
                break;
            case DEFEND:
                System.out.println(player.getName() + "은(는) 방어 자세를 취했다!");
                break;
            case ITEM:
                useItem(player);
                break;
        }
    }

    private void monsterAction(GameCharacter monster, GameCharacter player) {
        System.out.print(monster.getName() + "의 공격! ");
        attack(monster.getAtk(), player, command == DEFEND);
    }

    private void attack(int atk, GameCharacter target, boolean defending) {
        int damage = calculateDamage(atk, target.getDef(), defending);
        target.takeDamage(damage);
        System.out.println(target.getName() + "에게 " + damage + "의 데미지!");
    }

    private int calculateDamage(int atk, int def, boolean defending) {
        double damage = Math.max(1, atk - def / 2) * (0.9 + random.nextDouble() * 0.2);
        if (defending) damage *= 0.5;
        return Math.max(1, (int) Math.round(damage));
    }

    private void useSkill(GameCharacter player, GameCharacter monster) {
        player.useMp(selectedSkill.getMpCost());
        System.out.print(player.getName() + "의 " + selectedSkill.getName() + "! ");

        if (selectedSkill.getType() == SkillType.ATTACK) {
            attack(player.getAtk() + buffAtk + selectedSkill.getPower(), monster, false);
        } else if (selectedSkill.getType() == SkillType.HEAL) {
            player.heal(selectedSkill.getPower());
            System.out.println("HP " + selectedSkill.getPower() + " 회복!");
        } else {
            buffAtk += selectedSkill.getPower();
            System.out.println("이번 전투 동안 ATK +" + selectedSkill.getPower() + "!");
        }
    }

    private void useItem(GameCharacter player) {
        player.getInventory().remove(selectedItem);
        player.heal(selectedItem.getHp());
        player.restoreMp(selectedItem.getMp());
        System.out.println(player.getName() + "은(는) " + selectedItem.getName() + "을(를) 사용했다!");
    }

    private BattleResult win(GameCharacter player, GameCharacter monster) {
        System.out.println();
        System.out.println(monster.getName() + "을(를) 쓰러뜨렸다!");
        System.out.println("경험치 " + monster.getExp() + ", 골드 " + monster.getGold() + "G 획득!");
        player.addGold(monster.getGold());
        if (player.gainExp(monster.getExp())) {
            System.out.println("레벨 업! Lv" + player.getLevel() + "이 되었다!");
        }

        List<Item> drops = monster.getInventory();
        if (!drops.isEmpty() && random.nextInt(100) < 20) {
            Item drop = drops.get(random.nextInt(drops.size()));
            player.getInventory().add(drop);
            System.out.println(drop.getName() + "을(를) 얻었다!");
        }
        return BattleResult.WIN;
    }

    private BattleResult lose(GameCharacter player) {
        System.out.println();
        System.out.println(player.getName() + "은(는) 쓰러졌다...");
        return BattleResult.LOSE;
    }

    private int readInt() {
        System.out.print("> ");
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
