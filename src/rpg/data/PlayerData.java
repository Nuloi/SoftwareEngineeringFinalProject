package rpg.data;
import rpg.model.GameCharacter;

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

    public PlayerData(GameCharacter player) {

        this.name = player.getName();
        this.level = player.getLevel();
        this.exp = player.getExp();
        this.hp = player.getHp();
        this.maxHp = player.getMaxHp();
        this.mp = player.getMp();
        this.maxMp = player.getMaxMp();
        this.atk = player.getBaseAtk();
        this.def = player.getBaseDef();
        this.spd = player.getSpd();
        this.gold = player.getGold();
    }

    public GameCharacter toCharacter() {
        GameCharacter player = new GameCharacter(name, level, maxHp, maxMp, atk, def, spd, exp, gold);
        player.takeDamage(maxHp - hp);
        player.useMp(maxMp - mp);
        return player;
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
