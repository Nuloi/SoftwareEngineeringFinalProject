package rpg.dungeon;
import rpg.api.GameEvent;
import rpg.model.GameCharacter;

public class ShopEvent implements GameEvent {
	private Shop shop;

	public ShopEvent(Shop shop) {
		this.shop = shop;
	}

	@Override
    public void run(GameCharacter player) {
		System.out.println("떠돌이 상인을 만났습니다.");
		shop.open(player);
	}
}
