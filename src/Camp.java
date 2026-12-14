// 社團活動報名系統
// 對應規格：R1（營隊：報名費 2000 元，取消退 50%）

// 類別：Camp（營隊）
// 意義：一種活動。繼承 Activity，所以有編號、名稱、名額，也會算金額與退費。
// 作用：只交代自己和別種活動不同的地方：種類名稱、報名費、退費百分比。
public class Camp extends Activity {
    public Camp(String id, String name, int capacity) {
        super(id, name, capacity);
    }

    @Override
    public String getTypeName() {
        return "營隊";
    }

    @Override
    public int getBaseFee() {
        return 2000;
    }

    @Override
    public int getRefundPercent() {
        return 50;
    }
}
