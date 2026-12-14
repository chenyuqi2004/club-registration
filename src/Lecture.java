// 社團活動報名系統
// 對應規格：R1（講座：報名費 100 元，取消全額退費）

// 類別：Lecture（講座）
// 意義：一種活動。繼承 Activity，所以有編號、名稱、名額，也會算金額與退費。
// 作用：只交代自己和別種活動不同的地方：種類名稱、報名費、退費百分比。
public class Lecture extends Activity {
    public Lecture(String id, String name, int capacity) {
        super(id, name, capacity);
    }

    @Override
    public String getTypeName() {
        return "講座";
    }

    @Override
    public int getBaseFee() {
        return 100;
    }

    @Override
    public int getRefundPercent() {
        return 100;
    }
}
