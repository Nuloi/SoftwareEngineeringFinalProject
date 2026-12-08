package rpg.data;
import java.util.List;

public class SaveData {

	private PlayerData player;
	private List<InventoryData> inventory;
	private EquipmentData equipment;
	private List<String> skills;
	private ProgressData progress;
	
	public SaveData() {
		System.out.println("세이브 데이터가 비어있습니다!");
	}
	
	public SaveData(PlayerData player,List<InventoryData> inventory,EquipmentData equipment,List<String> skills,ProgressData progress) {

		this.player = player;
		this.inventory = inventory;
		this.equipment = equipment;
		this.skills = skills;
		this.progress = progress;
	}
	
	public PlayerData getPlayer() {
        return player;
    }

    public List<InventoryData> getInventory() {
        return inventory;
    }

    public EquipmentData getEquipment() {
        return equipment;
    }

    public List<String> getSkills() {
        return skills;
    }

    public ProgressData getProgress() {
        return progress;
    }
}
