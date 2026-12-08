package rpg.data;

public class ProgressData {

    private int clearedStage;

    public ProgressData() {
    }

    public ProgressData(int clearedStage) {
        this.clearedStage = clearedStage;
    }

    public int getClearedStage() {
        return clearedStage;
    }
}