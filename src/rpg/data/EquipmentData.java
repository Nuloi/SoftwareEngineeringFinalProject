package rpg.data;

public class EquipmentData {

    private String weapon;
    private String armor;

    public EquipmentData() {
    }

    public EquipmentData(String weapon, String armor) {
        this.weapon = weapon;
        this.armor = armor;
    }

    public String getWeapon() {
        return weapon;
    }

    public String getArmor() {
        return armor;
    }
}
