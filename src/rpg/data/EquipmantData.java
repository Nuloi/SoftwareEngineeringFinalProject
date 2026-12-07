package rpg.data;

public class InventoryData {

    private String id;
    private int count;

    public InventoryData() {
    }

    public InventoryData(String id, int count) {
        this.id = id;
        this.count = count;
    }

    public String getId() {
        return id;
    }

    public int getCount() {
        return count;
    }
}