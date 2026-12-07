package rpg.dungeon;

import rpg.api.GameEvent;
import rpg.model.GameCharacter;
import java.util.Scanner;

public class Shop{
	private int value;
	Scanner sc = new Scanner(System.in);
	
	public void open(GameCharacter player)
	{
		System.out.println("상점 주인 : 어서오시게! 구매하고 싶거나 팔고 싶은 게 있으면 말해주게!");
		System.out.println("1. 구매");
		System.out.println("2. 판매");
		System.out.println("0. 나가기");
		
		
		while(true) {
			System.out.println("숫자를 입력하세요. : ");
			value = sc.nextInt();
		
			if(value == 1) {
				System.out.println("상점 주인 : 그래! 구매하고 싶은 아이템이 있다면 골라주게!");
				buyShop(player);
			}
		
			else if (value == 2) {
				System.out.println("상점 주인 : 판매하고 싶은 물건이 있다면 얘기해주게! ");
				sellShop(player);
			}
			else if (value == 0) {
				System.out.println("상점 주인 : 또 찯아와주게!");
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
			System.out.println( "1. 포션 (20G)");
			System.out.println( "2. 하이포션 (50G)");
			System.out.println( "3. 에테르 (30G)");
			System.out.println( "4. 철검 (100G)");
			System.out.println( "5. 가죽갑옧 (80G)");
			System.out.println( "0. 나가기");
			System.out.println("숫자를 입력하세요. : ");
			value = sc.nextInt();
			
			if(value == 1) {
				if(player.getGold() < 20)
					System.out.println("상점 주인 : 이런.. 골드가 부족하네. 다른 아이템을 골라보게!");
				else {
					System.out.println("상점 주인 : 포션 1개 구매 고맙네!");
					
				}
			}
		
			else if (value == 2) {
				if(player.getGold() < 50)
					System.out.println("상점 주인 : 이런.. 골드가 부족하네. 다른 아이템을 골라보게!");
				else {
					System.out.println("상점 주인 : 하이포션 1개 구매 고맙네!");
					
				}
			}
			
			else if (value == 3) {
				if(player.getGold() < 30)
					System.out.println("상점 주인 : 이런.. 골드가 부족하네. 다른 아이템을 골라보게!");
				else {
					System.out.println("상점 주인 : 하이포션 1개 구매 고맙네!");
					
				}
			}
			
			else if (value == 4) {
				if(player.getGold() < 100)
					System.out.println("상점 주인 : 이런.. 골드가 부족하네. 다른 아이템을 골라보게!");
				else {
					System.out.println("상점 주인 : 철검 구매 고맙네!");
					
				}
			}
			
			else if (value == 5) {
				if(player.getGold() < 80)
					System.out.println("상점 주인 : 이런.. 골드가 부족하네. 다른 아이템을 골라보게!");
				else {
					System.out.println("상점 주인 : 가죽갑옷 구매 고맙네!");
					
				}
			}
			else if (value == 0) {
				System.out.println("상점 주인 : 다 구매한 것 같군. ");
				open(player);
			}
			else {
				System.out.println("상점 주인 : 잘못 선택한 것 같은데 다시 한번 골라주게!");
			}
		}
	}
	
	public void sellShop(GameCharacter player) {
		System.out.println(" === 상점(판매) ===  보유 골드: " + player.getGold() + "G");
		System.out.printf("판매를 원하는 아이템의 이름을 적어주십시오. : ");
		String sellProduct = sc.next();
		
	}
}
