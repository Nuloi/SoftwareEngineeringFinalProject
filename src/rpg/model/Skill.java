package rpg.model;

public class Skill {
    public static final Skill SLASH = new Skill("slash", "강타", 5, 8, SkillType.ATTACK);
    public static final Skill HEAL = new Skill("heal", "힐", 6, 25, SkillType.HEAL);
    public static final Skill FOCUS = new Skill("focus", "집중", 4, 4, SkillType.BUFF);

    private final String id;
    private final String name;
    private final int mpCost;
    private final int power;
    private final SkillType type;

    public Skill(String id, String name, int mpCost, int power, SkillType type) {
        this.id = id;
        this.name = name;
        this.mpCost = mpCost;
        this.power = power;
        this.type = type;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public int getMpCost() { return mpCost; }
    public int getPower() { return power; }
    public SkillType getType() { return type; }
}
