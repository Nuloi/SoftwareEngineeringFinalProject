package rpg.api;
import rpg.data.SaveData;

public interface SaveManager {
    abstract void save(SaveData data);
    abstract SaveData load();
}
