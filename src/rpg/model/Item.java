package rpg.model;

import java.util.List;

public class Item {
    public static final Item POTION = new Item("potion", "포션", ItemType.CONSUMABLE, 30, 0, 0, 0, 20);
    public static final Item HI_POTION = new Item("hi_potion", "하이포션", ItemType.CONSUMABLE, 80, 0, 0, 0, 50);
    public static final Item ETHER = new Item("ether", "에테르", ItemType.CONSUMABLE, 0, 20, 0, 0, 30);
    public static final Item IRON_SWORD = new Item("iron_sword", "철검", ItemType.WEAPON, 0, 0, 5, 0, 100);
    public static final Item LEATHER_ARMOR = new Item("leather_armor", "가죽갑옷", ItemType.ARMOR, 0, 0, 0, 3, 80);
    public static final List<Item> ALL = List.of(POTION, HI_POTION, ETHER, IRON_SWORD, LEATHER_ARMOR);

    private final String id;
    private final String name;
    private final ItemType type;
    private final int hp;
    private final int mp;
    private final int atk;
    private final int def;
    private final int price;

    public Item(String id, String name, ItemType type, int hp, int mp, int atk, int def, int price) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.hp = hp;
        this.mp = mp;
        this.atk = atk;
        this.def = def;
        this.price = price;
    }

    public static Item find(String id) {
        for (Item item : ALL) {
            if (item.getId().equals(id)) return item;
        }
        return null;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public ItemType getType() { return type; }
    public int getHp() { return hp; }
    public int getMp() { return mp; }
    public int getAtk() { return atk; }
    public int getDef() { return def; }
    public int getPrice() { return price; }
}
