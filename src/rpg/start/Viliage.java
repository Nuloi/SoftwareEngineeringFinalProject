package rpg.start;

import rpg.data.RealSaveManager;
import rpg.model.GameCharacter;
import rpg.dungeon.Dungeon;
import rpg.dungeon.Shop;
import java.util.Scanner;

public class Viliage {

	GameCharacter player;
	public Viliage() {
		
	}
	
	public Viliage(GameCharacter player) {
		this.player = player;
	}
	
	public void selectMenu() {
		System.out.println("------- 마을 -------");
		System.out.println("현재 마을에 있습니다. 원하시는 행동울 선택하십시오.");
		System.out.println("1. 던전 입장");
		System.out.println("2. 플레이어 스탯 표시");
		System.out.println("3. 마을 상점");
		System.out.println("4. 게임 종료");
		System.out.println("입력창 : ");
		Scanner sc = new Scanner(System.in);
		int value = sc.nextInt();
		
		if(value == 1) {
			System.out.println("던전으로 입장합니다!");
			Dungeon dungeon = new Dungeon();
		}
		
		else if(value == 2) {
			System.out.println("플레이어의 상태를 표시합니다.");
			player.printStatus();
		}
		
		else if(value == 3) {
			System.out.println("마을 안 상점으로 입장합니다!");
			Shop shop = new Shop();
			shop.open(player);
			
		}
		
		else if(value == 4) {
			System.out.println("저장 후 게임을 종료합니다.");
			RealSaveManager saveManager = new RealSaveManager();
            saveManager.save(player);
            System.exit(0);
		}
	}
}

