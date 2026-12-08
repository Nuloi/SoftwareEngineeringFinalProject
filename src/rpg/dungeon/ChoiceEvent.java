package rpg.dungeon;

import rpg.api.GameEvent;
import rpg.model.GameCharacter;
import rpg.model.Item;
import rpg.util.Input;

import java.util.Random;
public class ChoiceEvent implements GameEvent{
	private int randomValue = 0;
	
	private int choiceValue = 0;
	private Random random = new Random();
	
	@Override 
	public void run(GameCharacter player) {
		randomValue = random.nextInt(100);
		// 25%의 확률로 랜덤 이벤트 4종 중 하나가 발생함
		if(randomValue < 25){
			System.out.println("수상한 상자를 발견했다! 일정 확률로 골드를 얻을 수 있다.");
			System.out.println("1. 상자를 연다.");
			System.out.println("2. 그냥 지나간다.");
			while(true) {
				System.out.printf("숫자를 입력하세요. : ");
				choiceValue = Input.readInt();
				//상자를 고를 시 일정 확률로 아이템을 얻거나 아무것도 못 얻을 수 있다.
				if(choiceValue == 1) {
					randomValue = random.nextInt(100);
					if(randomValue < 40) {
					// 10G ~ 100G(10 단위)범위 내의 골드를 얻는다.
					int secret = 10 * (random.nextInt(9) + 1);
					System.out.println(player.getName()+ "이(가)" + secret + "G를 얻었다!");
					player.addGold(secret);
					break;
				}
				else {
					System.out.println("아무것도 얻지 못했다...");
					break;
					}
				}
			
				else if(choiceValue == 2)
				{
					System.out.println("상자를 지나쳤다...");
					break;
				}
				else
					System.out.println("숫자를 다시 입력하세요!");
			};
		}
		
		else if (randomValue < 50){
			System.out.println("지나가는 길에 수상한 사람을 발견했다!");
			System.out.println("??? : 이봐. 나에게 골드를 주면 보상을 해주지.");
            System.out.println("??? : 100G를 주겠나?");
            System.out.println("1. 준다.");
            System.out.println("2. 안 준다.");
            while(true) {
                System.out.printf("숫자를 입력하세요. : "); 
                choiceValue = Input.readInt();
                if(choiceValue == 1) {
                    if(player.getGold() >= 100) {
                        player.addGold(-100);
                        System.out.println("??? : 골드 고맙군... 여기 보상이다.");
                        randomValue = random.nextInt(100);
                        Item reward;
                        if(randomValue < 25)
                            reward = Item.POTION;
                        else if(randomValue < 50)
                            reward = Item.HI_POTION;
                        else if(randomValue < 75)
                            reward = Item.ETHER;
                        else
                            reward = Item.IRON_SWORD;
                        System.out.println("??? : 보상으로 " + reward.getName() + "을(를) 주지!");
                        // 보상 처리
                        if(reward == Item.IRON_SWORD)
                            player.equip(reward);
                        else
                            player.getInventory().add(reward);
                        break;
                    }
                    else {
                        System.out.println("??? : 골드가 부족하잖아. 괜한 부탁을 했군...");
                        System.out.println("수상한 사람이 떠났다!");
                        break;
                    }
                }
                else if(choiceValue == 2) {
                    System.out.println("??? : 그래, 나중에 기회가 있겠지.");
                    System.out.println("수상한 사람이 떠났다!");
                    break;
                }
                else {
                    System.out.println("숫자를 다시 입력하세요!");
                }
            }
		}
		
		else if (randomValue < 75){
			System.out.println("두 갈래길이 있다. 선택에 따라 무사히 지나갈 수 있거나 피해를 입을 수도 있다.");
			System.out.println("1. 왼쪽 길");
			System.out.println("2. 오른쪽 길");
			while(true) {
				System.out.printf("숫자를 입력하세요. : ");
				choiceValue = Input.readInt();
				if(choiceValue == 1) {
					randomValue = random.nextInt(100);
					if(randomValue < 50) {
						System.out.println("무사히 지나갔다!");
						break;
					}
					else {
						System.out.println("바닥에 있는 가시를 밝아 상처가 났다!");
						int damage = (random.nextInt(4)+1);
						System.out.println(damage + "데미지를 받았다!");
                        player.takeDamage(damage);
						
						break;
					}
				}
			
				else if(choiceValue == 2){
					randomValue = random.nextInt(100);
					if(randomValue < 50) {
						System.out.println("바닥에 있는 가시를 밝아 상처가 났다!");
						int damage = (random.nextInt(4)+1);
						System.out.println(damage + "데미지를 받았다!");
                        player.takeDamage(damage);
						break;
					}
					else {
						System.out.println("무사히 지나갔다!");
						break;
					}
				}
				else
					System.out.println("숫자를 다시 입력하세요!");
			};
			
		}
		else if (randomValue <= 100){
			System.out.println("꺼지지 않은 모닥불을 발견했다! 잠시 쉬어 간다.");
			player.heal(20);
			player.restoreMp(10);
			System.out.println("HP 20, MP 10을 회복했다!");
		}
	}
	
	
	//테스트를 위한 메인 매서드
	 public static void main(String[] args)
	    {
	     GameCharacter player  = new GameCharacter("아무개", 1, 50, 20, 10, 10, 10, 0, 0);  
		 ChoiceEvent event = new ChoiceEvent();
		 event.run(player);
		 
	        
	    }

}