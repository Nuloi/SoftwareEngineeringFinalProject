package rpg.data;

import rpg.data.SaveData;
import rpg.api.SaveManager;

//gson 라이브러리 불러오기
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParseException;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class RealSaveManager implements SaveManager {
	private final Gson gson = new GsonBuilder().setPrettyPrinting().create();
	// json 파일 저장할 경로
	private Path savePath = Paths.get("saves", "save.json");
	
	public void save(SaveData data) {
		
		//데이터를 작성할 수 잇는 newBufferedWriter를 생성 후 try로 객체를 json 형식으로 파일에 작성
		try {
			Files.createDirectories(savePath.getParent());
			
			try (var writer = Files.newBufferedWriter(savePath, StandardCharsets.UTF_8)) {
		    gson.toJson(data, writer);
			}
			System.out.println("게임 저장 완료!");
		}
		
		catch (IOException e) {
            System.out.println("게임 저장 실패!");
            e.printStackTrace();
        }
	}
    public SaveData load() {
    	 // 파일 존재 여부 확인
        if (!Files.exists(savePath)) {

            System.out.println("저장 파일이 없습니다.");
            return null;
        }

        try (var reader = Files.newBufferedReader(
                savePath, StandardCharsets.UTF_8)) {

            SaveData data = gson.fromJson(reader, SaveData.class);

            if (data == null) {
                System.out.println("저장 데이터가 비어 있습니다.");
                return null;
            }

            System.out.println("게임 불러오기 완료!");

            return data;

        	} 
        	catch (IOException | JsonParseException e) {
        		System.out.println("게임 불러오기 실패!");
        		e.printStackTrace();
        		return null;
        	}
    	
    }

}