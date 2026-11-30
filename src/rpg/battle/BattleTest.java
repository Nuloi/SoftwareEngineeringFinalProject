package rpg.battle;

import rpg.api.BattleResult;
import rpg.api.BattleSystem;
import rpg.api.MonsterFactory;
import rpg.model.GameCharacter;
import rpg.model.Item;

public class BattleTest {
    public static void main(String[] args) {
        BattleSystem battle = new TurnBattleSystem();
        MonsterFactory monsters = new StageMonsterFactory();
        GameCharacter player = new GameCharacter("용사");
        player.getInventory().add(Item.POTION);
        player.getInventory().add(Item.POTION);
        player.getInventory().add(Item.ETHER);

        for (int i = 0; i < 3; i++) {
            if (battle.fight(player, monsters.createNormal(1)) == BattleResult.LOSE) return;
        }
        System.out.println(battle.fight(player, monsters.createBoss(1)));
    }
}
