package rpg.start;

import rpg.api.BattleSystem;
import rpg.api.MonsterFactory;
import rpg.api.SaveManager;
import rpg.battle.StageMonsterFactory;
import rpg.battle.TurnBattleSystem;
import rpg.data.RealSaveManager;
import rpg.data.SaveData;
import rpg.dungeon.Dungeon;
import rpg.dungeon.Shop;
import rpg.model.GameCharacter;
import rpg.model.Item;
import rpg.util.Input;

public class GameStart {
    public static void main(String[] args) {
        BattleSystem battle = new TurnBattleSystem();
        MonsterFactory monsters = new StageMonsterFactory();
        Shop shop = new Shop();
        SaveManager saveManager = new RealSaveManager();
        Dungeon dungeon = new Dungeon(battle, monsters, shop);

        Input.clear();
        System.out.println("=== 텍스트 RPG ===");
        System.out.println("1. 새 게임");
        System.out.println("2. 불러오기");
        System.out.printf("입력창 : ");

        GameCharacter player = null;
        if (Input.readInt() == 2) {
            SaveData data = saveManager.load();
            if (data != null && data.getPlayer() != null) {
                player = data.toCharacter();
                dungeon.setClearedStage(data.getClearedStage());
            }
        }

        if (player == null) {
            System.out.printf("이름을 입력하세요 : ");
            String name = Input.readLine();
            player = new GameCharacter(name.isEmpty() ? "용사" : name);
            player.getInventory().add(Item.POTION);
            player.getInventory().add(Item.POTION);
        }

        new Viliage(player, dungeon, shop, saveManager).selectMenu();
    }
}
