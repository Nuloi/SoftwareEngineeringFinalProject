package rpg.battle;

import java.util.Random;

import rpg.api.MonsterFactory;
import rpg.model.GameCharacter;
import rpg.model.Item;

public class StageMonsterFactory implements MonsterFactory {
    private final Random random = new Random();

    @Override
    public GameCharacter createNormal(int stage) {
        GameCharacter monster;
        switch (random.nextInt(3)) {
            case 0:
                monster = create("슬라임", stage, 30, 8, 2, 3, 10, 8);
                break;
            case 1:
                monster = create("고블린", stage, 35, 9, 3, 6, 15, 12);
                break;
            default:
                monster = create("박쥐", stage, 25, 9, 1, 9, 12, 10);
                break;
        }
        monster.getInventory().add(Item.POTION);
        monster.getInventory().add(Item.ETHER);
        return monster;
    }

    @Override
    public GameCharacter createBoss(int stage) {
        GameCharacter boss = create("킹슬라임", stage, 80, 12, 4, 4, 60, 80);
        boss.getInventory().add(Item.HI_POTION);
        boss.getInventory().add(Item.IRON_SWORD);
        boss.getInventory().add(Item.LEATHER_ARMOR);
        return boss;
    }

    private GameCharacter create(String name, int stage, int hp, int atk, int def, int spd, int exp, int gold) {
        int n = Math.max(1, stage) - 1;
        return new GameCharacter(name, n + 1, hp + n * hp / 2, 0, atk + n * 3, def + n * 2, spd + n, exp + n * exp, gold + n * gold);
    }
}
