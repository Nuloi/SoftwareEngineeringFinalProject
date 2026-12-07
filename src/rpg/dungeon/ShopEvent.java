package rpg.dungeon;
import rpg.api.GameEvent;
import rpg.model.GameCharacter;

public class ShopEvent implements GameEvent {
	@Override 
    public void run(GameCharacter player) {
		System.out.println("상점에 왔습니다.");
		Shop shop = new Shop();
		shop.open(player);
	}
}
