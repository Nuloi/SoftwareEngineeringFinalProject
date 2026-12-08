package rpg.api;
import rpg.model.GameCharacter;

public interface GameEvent {
	public abstract void run(GameCharacter player);
}
