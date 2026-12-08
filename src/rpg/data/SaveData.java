package rpg.data;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import rpg.model.GameCharacter;
import rpg.model.Item;
import rpg.model.Skill;

public class SaveData {

	private PlayerData player;
	private List<InventoryData> inventory;
	private EquipmentData equipment;
	private List<String> skills;
	private ProgressData progress;
	
	public SaveData() {
	}
	
	public SaveData(PlayerData player,List<InventoryData> inventory,EquipmentData equipment,List<String> skills,ProgressData progress) {

		this.player = player;
		this.inventory = inventory;
		this.equipment = equipment;
		this.skills = skills;
		this.progress = progress;
	}
	
	public static SaveData from(GameCharacter player, int clearedStage) {
		List<InventoryData> inventory = new ArrayList<>();
		for (Item item : Item.ALL) {
			int count = Collections.frequency(player.getInventory(), item);
			if (count > 0) inventory.add(new InventoryData(item.getId(), count));
		}
		List<String> skills = new ArrayList<>();
		for (Skill skill : player.getSkills()) skills.add(skill.getId());
		EquipmentData equipment = new EquipmentData(
				player.getWeapon() == null ? null : player.getWeapon().getId(),
				player.getArmor() == null ? null : player.getArmor().getId());
		return new SaveData(new PlayerData(player), inventory, equipment, skills, new ProgressData(clearedStage));
	}

	public GameCharacter toCharacter() {
		GameCharacter character = player.toCharacter();
		if (inventory != null) {
			for (InventoryData data : inventory) {
				Item item = Item.find(data.getId());
				for (int i = 0; item != null && i < data.getCount(); i++) character.getInventory().add(item);
			}
		}
		if (equipment != null) {
			if (Item.find(equipment.getWeapon()) != null) character.equip(Item.find(equipment.getWeapon()));
			if (Item.find(equipment.getArmor()) != null) character.equip(Item.find(equipment.getArmor()));
		}
		if (skills != null) {
			for (String id : skills) {
				if (Skill.find(id) != null) character.getSkills().add(Skill.find(id));
			}
		}
		return character;
	}

	public int getClearedStage() {
		return progress == null ? 0 : progress.getClearedStage();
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
