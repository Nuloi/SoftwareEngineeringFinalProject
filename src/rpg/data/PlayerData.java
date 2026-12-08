package rpg.data;
import rpg.

public class PlayerData {

    private String name;

    private int level;
    private int exp;

    private int hp;
    private int maxHp;

    private int mp;
    private int maxMp;

    private int atk;
    private int def;
    private int spd;

    private int gold;

    public PlayerData() {
    }

    public PlayerData(Player player) {

        this.name = player.getName();
        this.level = player.getLevel();
        this.exp = player.getExp();
        this.hp = player.getHealthPoint();
        this.maxHp = player.getMaxHealthPoint();
        this.mp = player.getMp();
        this.maxMp = player.getMaxMp();
        this.atk = player.getStrength();
        this.def = player.getDef();
        this.spd = player.getSpd();
        this.gold = player.getGold();
    }

    public String getName() {
        return name;
    }

    public int getLevel() {
        return level;
    }

    public int getExp() {
        return exp;
    }

    public int getHp() {
        return hp;
    }

    public int getMaxHp() {
        return maxHp;
    }

    public int getMp() {
        return mp;
    }

    public int getMaxMp() {
        return maxMp;
    }

    public int getAtk() {
        return atk;
    }

    public int getDef() {
        return def;
    }

    public int getSpd() {
        return spd;
    }

    public int getGold() {
        return gold;
    }
}
