package rpg.model;

import java.util.ArrayList;
import java.util.List;

public class GameCharacter {
    private final String name;
    private int level;
    private int exp;
    private int gold;
    private int hp;
    private int maxHp;
    private int mp;
    private int maxMp;
    private int atk;
    private int def;
    private int spd;
    private Item weapon;
    private Item armor;
    private final List<Item> inventory = new ArrayList<>();
    private final List<Skill> skills = new ArrayList<>();

    public GameCharacter(String name) {
        this(name, 1, 50, 20, 10, 5, 5, 0, 0);
        skills.add(Skill.SLASH);
        skills.add(Skill.HEAL);
        skills.add(Skill.FOCUS);
    }

    public GameCharacter(String name, int level, int maxHp, int maxMp, int atk, int def, int spd, int exp, int gold) {
        this.name = name;
        this.level = level;
        this.maxHp = maxHp;
        this.hp = maxHp;
        this.maxMp = maxMp;
        this.mp = maxMp;
        this.atk = atk;
        this.def = def;
        this.spd = spd;
        this.exp = exp;
        this.gold = gold;
    }

    public void takeDamage(int amount) {
        hp = Math.max(0, hp - amount);
    }

    public void heal(int amount) {
        hp = Math.min(maxHp, hp + amount);
    }

    public void restoreMp(int amount) {
        mp = Math.min(maxMp, mp + amount);
    }

    public boolean useMp(int amount) {
        if (mp < amount) return false;
        mp -= amount;
        return true;
    }

    public boolean isDead() {
        return hp <= 0;
    }

    public void addGold(int amount) {
        gold = Math.max(0, gold + amount);
    }

    public boolean gainExp(int amount) {
        exp += amount;
        boolean levelUp = false;
        while (exp >= level * 20) {
            exp -= level * 20;
            level++;
            maxHp += 10;
            maxMp += 5;
            atk += 2;
            def += 1;
            spd += 1;
            hp = maxHp;
            mp = maxMp;
            levelUp = true;
        }
        return levelUp;
    }

    public void equip(Item item) {
        if (item.getType() == ItemType.WEAPON) {
            if (weapon != null) inventory.add(weapon);
            weapon = item;
        }
        if (item.getType() == ItemType.ARMOR) {
            if (armor != null) inventory.add(armor);
            armor = item;
        }
    }

    public void printStatus() {
        System.out.printf("[%s] Lv%d  EXP %d/%d  골드 %dG%n", name, level, exp, level * 20, gold);
        System.out.printf("HP %d/%d  MP %d/%d%n", hp, maxHp, mp, maxMp);
        System.out.printf("ATK %d  DEF %d  SPD %d%n", getAtk(), getDef(), spd);
        System.out.println("무기: " + (weapon == null ? "없음" : weapon.getName())
                + "  방어구: " + (armor == null ? "없음" : armor.getName()));
    }

    public String getName() { return name; }
    public int getLevel() { return level; }
    public int getExp() { return exp; }
    public int getGold() { return gold; }
    public int getHp() { return hp; }
    public int getMaxHp() { return maxHp; }
    public int getMp() { return mp; }
    public int getMaxMp() { return maxMp; }
    public int getBaseAtk() { return atk; }
    public int getBaseDef() { return def; }
    public int getAtk() { return atk + (weapon == null ? 0 : weapon.getAtk()); }
    public int getDef() { return def + (armor == null ? 0 : armor.getDef()); }
    public int getSpd() { return spd; }
    public Item getWeapon() { return weapon; }
    public Item getArmor() { return armor; }
    public List<Item> getInventory() { return inventory; }
    public List<Skill> getSkills() { return skills; }
}
