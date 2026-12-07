package rpg.api;

public interface BattleSystem {
	public abstract BattleResult fight(Player player, Monster monster);
}

