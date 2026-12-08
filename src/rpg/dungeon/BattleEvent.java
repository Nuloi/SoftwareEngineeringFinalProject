package rpg.dungeon;
import rpg.api.BattleSystem;
import rpg.api.GameEvent;
import rpg.api.MonsterFactory;
import rpg.model.GameCharacter;

public class BattleEvent implements GameEvent{
	private BattleSystem battle;
	private MonsterFactory monsters;
	private int stage;

	public BattleEvent(BattleSystem battle, MonsterFactory monsters, int stage) {
		this.battle = battle;
		this.monsters = monsters;
		this.stage = stage;
	}

    @Override
	public void run(GameCharacter player) {
		battle.fight(player, monsters.createNormal(stage));
	}
}
