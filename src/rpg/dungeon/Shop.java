package rpg.dungeon;

import rpg.model.GameCharacter;
import rpg.model.Item;
import rpg.model.ItemType;
import rpg.util.Input;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Shop{

	public void open(GameCharacter player)
	{
		System.out.println("상점 주인 : 어서오시게! 구매하고 싶거나 팔고 싶은 게 있으면 말해주게!");

		while(true) {
			System.out.println("1. 구매");
			System.out.println("2. 판매");
			System.out.println("0. 나가기");
			System.out.printf("숫자를 입력하세요. : ");
			int value = Input.readInt();

			if(value == 1) {
				System.out.println("상점 주인 : 그래! 구매하고 싶은 아이템이 있다면 골라주게!");
				buyShop(player);
			}

			else if (value == 2) {
				System.out.println("상점 주인 : 판매하고 싶은 물건이 있다면 얘기해주게! ");
				sellShop(player);
			}
			else if (value == 0) {
				System.out.println("상점 주인 : 또 찾아와주게!");
				break;
			}

			else {
				System.out.println("상점 주인 : 잘못 선택한 것 같은데 다시 한번 골라주게!");
			}
		}
	}

	public void buyShop(GameCharacter player) {
		while(true) {
			System.out.println(" === 상점(구매) ===  보유 골드: " + player.getGold() + "G");
			for (int i = 0; i < Item.ALL.size(); i++) {
				Item item = Item.ALL.get(i);
				System.out.println((i + 1) + ". " + item.getName() + " (" + item.getPrice() + "G)");
			}
			System.out.println( "0. 나가기");
			System.out.printf("숫자를 입력하세요. : ");
			int value = Input.readInt();

			if (value == 0) {
				System.out.println("상점 주인 : 다 구매한 것 같군. ");
				return;
			}
			if (value < 1 || value > Item.ALL.size()) {
				System.out.println("상점 주인 : 잘못 선택한 것 같은데 다시 한번 골라주게!");
				continue;
			}

			Item item = Item.ALL.get(value - 1);
			if (player.getGold() < item.getPrice()) {
				System.out.println("상점 주인 : 이런.. 골드가 부족하네. 다른 아이템을 골라보게!");
				continue;
			}

			player.addGold(-item.getPrice());
			if (item.getType() == ItemType.CONSUMABLE)
				player.getInventory().add(item);
			else
				player.equip(item);
			System.out.println("상점 주인 : " + item.getName() + " 구매 고맙네!");
		}
	}

	public void sellShop(GameCharacter player) {
		while(true) {
			System.out.println(" === 상점(판매) ===  보유 골드: " + player.getGold() + "G");
			List<Item> items = new ArrayList<>();
			for (Item item : player.getInventory()) {
				if (!items.contains(item)) items.add(item);
			}
			if (items.isEmpty()) {
				System.out.println("상점 주인 : 팔 물건이 없는 것 같군.");
				return;
			}

			for (int i = 0; i < items.size(); i++) {
				Item item = items.get(i);
				System.out.println((i + 1) + ". " + item.getName() + " x" + Collections.frequency(player.getInventory(), item)
						+ " (" + item.getPrice() / 2 + "G)");
			}
			System.out.println( "0. 나가기");
			System.out.printf("숫자를 입력하세요. : ");
			int value = Input.readInt();

			if (value == 0)
				return;
			if (value < 1 || value > items.size()) {
				System.out.println("상점 주인 : 잘못 선택한 것 같은데 다시 한번 골라주게!");
				continue;
			}

			Item item = items.get(value - 1);
			player.getInventory().remove(item);
			player.addGold(item.getPrice() / 2);
			System.out.println("상점 주인 : " + item.getName() + "을(를) " + item.getPrice() / 2 + "G에 사겠네!");
		}
	}
}
