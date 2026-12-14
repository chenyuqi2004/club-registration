// 社團活動報名系統
// 對應規格：R1（出遊：報名費 800 元，取消不退費）

// 類別：Trip（出遊）
// 意義：一種活動。繼承 Activity，所以有編號、名稱、名額，也會算金額與退費。
// 作用：只交代自己和別種活動不同的地方：種類名稱、報名費、退費百分比。
public class Trip extends Activity {
    public Trip(String id, String name, int capacity) {
        super(id, name, capacity);
    }

    @Override
    public String getTypeName() {
        return "出遊";
    }

    @Override
    public int getBaseFee() {
        return 800;
    }

    @Override
    public int getRefundPercent() {
        return 0;
    }
}
