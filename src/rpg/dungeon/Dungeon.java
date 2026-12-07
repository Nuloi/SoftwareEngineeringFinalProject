package rpg.dungeon;

import rpg.api.GameEvent;
import rpg.model.GameCharacter;
import java.util.Map;
import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;
import java.util.Random;

public class Dungeon {
	//총 스테이지 수와 현재 스테이지
	private int totalStage = 10;
	private int currentStage = 1;
	
	//던전 입장 상태를 문자열로 저장
	private String status = "ready";
	
	//랜덤 이벤트 확률을 0~100 사이 숫자로 정의
	private int battleRate = 60;
	private int shopRate = 15;
	private int choiceRate = 15;
	//현재 이벤트 상태를 표시하는 맵
	private Map<String, Object> currentEvent = null;
	//스테이지 진행 상태 저장하는 리스트
	private List<Map<String, Object>> stageHistory = new ArrayList<>();
	private Random  random = new Random();
	
	
	
	//던전 생성자
	public Dungeon() {
		
	}
	public Dungeon(FakeBattleSystem battle, FakeMonsterFactroy monsters, FakeShop shop) {
		
	}
	
	public void startDungeon() {
		if(!status.equals("running"))
			System.out.println("------- 이미 입장한 던전입니다! -------");
		
		System.out.println("------- 던전에 입장했습니다. -------");
		status = "running";
		nextStage();
	}
	
	//발생할 랜덤 이벤트명을 저장하는 문자열 생성
	public String decideEvent() {
		int value = random.nextInt(100);
		System.out.println(value);
		if (value < battleRate) {
            return "BATTLE";
        }
		
		else if (value < battleRate + shopRate) {
            return "SHOP";
        }
		
		else
			return "CHOICE";
	}
	
	//다음 스테이지 진행(decideEvent의 결과에 따라 랜덤 이벤트 발생)
	public void nextStage(){
		if(!status.equals("running"))
			return;
		
		currentStage += 1;

		
		
	}
	
	public void showCurrentStage() {
		System.out.println("현재 스테이지 : " + currentStage + "스테이지");
		String event = decideEvent();
		switch(event) {
		case "BATTLE":
			System.out.println("전투 이벤트 발생!");
			//몬스터 생성 및 전투 돌입
			
			BattleEvent battle = new BattleEvent();

		
		case "SHOP":
			System.out.println("전투 이벤트 발생!");
			//상점 이벤트 발생
			ShopEvent shop = new ShopEvent();
			shop.run(player);
		
		case "CHOICE":
			System.out.println("선택지 이벤트 발생!");
			//선택지 돌입
			ChoiceEvent choice = new ChoiceEvent();
			choice.run(player);
		}
	}
	
	 public void completeEvent(String result) {

	        if (!status.equals("RUNNING") || currentEvent == null) {

	            System.out.println("진행 중인 이벤트가 없습니다.");
	            return;
	        }

	        // 현재 이벤트 기록
	        Map<String, Object> history = new HashMap<>();

	        history.putAll(currentEvent);
	        history.put("result", result);

	        stageHistory.add(history);

	        System.out.println(
	                currentStage + " 스테이지 종료!"
	        );

	        // 보스전 종료 시 던전 클리어
	        if (currentStage == totalStages) {
	            clearDungeon();
	            return;
	        }

	        // 다음 스테이지 진행
	        nextStage();
	    }
	public static void main(String args[]) {
		Dungeon dungeon = new Dungeon();
		System.out.println(dungeon.decideEvent());
	}
}

