// 社團活動報名系統
// 對應規格：R2（非社員付原價，同時最多報名 1 場）

// 類別：Guest（非社員）
// 意義：一種報名者，實作 Participant 介面。
// 作用：回答報名系統的問題：我是誰、打幾折、最多能報幾場。
public class Guest implements Participant {
    private final String id;
    private final String name;

    public Guest(String id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public String getId() {
        return id;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String getTypeName() {
        return "非社員";
    }

    @Override
    public int getDiscountPercent() {
        return 100;
    }

    @Override
    public int getMaxActivities() {
        return 1;
    }
}
