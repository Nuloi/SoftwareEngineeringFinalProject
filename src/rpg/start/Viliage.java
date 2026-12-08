package rpg.start;

import rpg.api.SaveManager;
import rpg.data.SaveData;
import rpg.model.GameCharacter;
import rpg.dungeon.Dungeon;
import rpg.dungeon.Shop;
import rpg.util.Input;

public class Viliage {

	private GameCharacter player;
	private Dungeon dungeon;
	private Shop shop;
	private SaveManager saveManager;

	public Viliage(GameCharacter player, Dungeon dungeon, Shop shop, SaveManager saveManager) {
		this.player = player;
		this.dungeon = dungeon;
		this.shop = shop;
		this.saveManager = saveManager;
	}

	public void selectMenu() {
		while(true) {
			System.out.println();
			System.out.println("------- 마을 -------");
			System.out.println("현재 마을에 있습니다. 원하시는 행동을 선택하십시오.");
			System.out.println("1. 던전 입장");
			System.out.println("2. 플레이어 스탯 표시");
			System.out.println("3. 마을 상점");
			System.out.println("4. 게임 종료");
			System.out.printf("입력창 : ");
			int value = Input.readInt();

			if(value == 1) {
				System.out.println("던전으로 입장합니다!");
				enterDungeon();
			}

			else if(value == 2) {
				System.out.println("플레이어의 상태를 표시합니다.");
				player.printStatus();
			}

			else if(value == 3) {
				System.out.println("마을 안 상점으로 입장합니다!");
				shop.open(player);
			}

			else if(value == 4) {
				System.out.println("저장 후 게임을 종료합니다.");
				save();
				return;
			}

			else {
				System.out.println("숫자를 다시 입력하세요!");
			}
		}
	}

	private void enterDungeon() {
		if(dungeon.startDungeon(player)) {
			if(dungeon.isAllCleared())
				System.out.println("모든 스테이지를 클리어했다! 축하합니다!");
		}
		else {
			int lost = player.getGold() * 3 / 10;
			player.addGold(-lost);
			System.out.println("마을로 귀환했다... 골드 " + lost + "G를 잃었다.");
		}

		player.heal(player.getMaxHp());
		player.restoreMp(player.getMaxMp());
		System.out.println("마을에서 휴식해 HP와 MP가 모두 회복되었다.");
		save();
	}

	private void save() {
		saveManager.save(SaveData.from(player, dungeon.getClearedStage()));
	}
}
