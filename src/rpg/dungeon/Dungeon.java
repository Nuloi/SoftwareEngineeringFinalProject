package rpg.dungeon;

import rpg.api.BattleResult;
import rpg.api.BattleSystem;
import rpg.api.GameEvent;
import rpg.api.MonsterFactory;
import rpg.model.GameCharacter;
import java.util.Random;

public class Dungeon {
	//총 스테이지 수와 현재 스테이지
	private int totalStage = 10;
	private int currentStage = 1;
	private int clearedStage = 0;
	private int eventCount = 5;

	//랜덤 이벤트 확률을 0~100 사이 숫자로 정의
	private int battleRate = 60;
	private int shopRate = 15;
	private int choiceRate = 25;

	private BattleSystem battle;
	private MonsterFactory monsters;
	private Shop shop;
	private Random  random = new Random();

	//던전 생성자
	public Dungeon(BattleSystem battle, MonsterFactory monsters, Shop shop) {
		this.battle = battle;
		this.monsters = monsters;
		this.shop = shop;
	}

	public boolean startDungeon(GameCharacter player) {
		System.out.println("------- 던전에 입장했습니다. -------");
		showCurrentStage();

		for (int i = 1; i <= eventCount; i++) {
			System.out.println();
			System.out.println("[이벤트 " + i + "/" + eventCount + "]");
			createEvent(decideEvent()).run(player);
			if (player.isDead())
				return false;
		}

		System.out.println();
		System.out.println("------- 보스 등장! -------");
		if (battle.fight(player, monsters.createBoss(currentStage)) == BattleResult.LOSE)
			return false;

		System.out.println(currentStage + " 스테이지 클리어!");
		nextStage();
		return true;
	}

	//발생할 랜덤 이벤트명을 저장하는 문자열 생성
	public String decideEvent() {
		int value = random.nextInt(battleRate + shopRate + choiceRate);
		if (value < battleRate) {
            return "BATTLE";
        }

		else if (value < battleRate + shopRate) {
            return "SHOP";
        }

		else
			return "CHOICE";
	}

	public GameEvent createEvent(String event) {
		switch(event) {
		case "BATTLE":
			System.out.println("전투 이벤트 발생!");
			//몬스터 생성 및 전투 돌입
			return new BattleEvent(battle, monsters, currentStage);
		case "SHOP":
			System.out.println("상점 이벤트 발생!");
			//상점 이벤트 발생
			return new ShopEvent(shop);
		default:
			System.out.println("선택지 이벤트 발생!");
			//선택지 돌입
			return new ChoiceEvent();
		}
	}

	//다음 스테이지 진행
	public void nextStage(){
		clearedStage = currentStage;
		if (currentStage < totalStage)
			currentStage += 1;
	}

	public void showCurrentStage() {
		System.out.println("현재 스테이지 : " + currentStage + "스테이지");
	}

	public boolean isAllCleared() {
		return clearedStage >= totalStage;
	}

	public int getClearedStage() {
		return clearedStage;
	}

	public void setClearedStage(int clearedStage) {
		this.clearedStage = clearedStage;
		currentStage = Math.min(totalStage, clearedStage + 1);
	}
}
