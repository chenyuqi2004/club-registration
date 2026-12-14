// 社團活動報名系統
// 對應規格：R1（費用與退費依活動種類）、R3（金額計算）

// 類別：Activity（活動，抽象類別）
// 意義：一場可以報名的活動。講座、營隊、出遊都是一種活動。
// 作用：「怎麼算應繳金額、怎麼算退費」的公式大家都一樣，寫在這裡；
//       「報名費多少、退幾成」依種類不同，交給子類別覆寫（同第 9 週的包裹運費範例）。
//       新增一種活動時，只要多寫一個子類別，報名系統不用修改。
public abstract class Activity {
    // id：活動編號，例如 CAMP-01。name：活動名稱。capacity：名額（R4）。
    private final String id;
    private final String name;
    private final int capacity;

    public Activity(String id, String name, int capacity) {
        this.id = id;
        this.name = name;
        this.capacity = capacity;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getCapacity() {
        return capacity;
    }

    // 以下三個抽象方法沒有內容，每個子類別一定要覆寫，忘記寫會編譯失敗。
    // getTypeName：種類名稱，例如「營隊」。
    public abstract String getTypeName();

    // getBaseFee：原價報名費（R1）。
    public abstract int getBaseFee();

    // getRefundPercent：取消時退幾 %（R1），例如 50 代表退一半。
    public abstract int getRefundPercent();

    // calculateFee：算這個人報名要繳多少錢（R3）。
    // 原價 × 這個人的折扣百分比 ÷ 100；整數相除會自動捨去小數。
    // 例：營隊 2000 元，社員折扣 90 → 2000 * 90 / 100 = 1800。
    public int calculateFee(Participant participant) {
        return getBaseFee() * participant.getDiscountPercent() / 100;
    }

    // calculateRefund：算取消時退多少錢（R3）。
    // 例：實付 1800 元，營隊退 50% → 1800 * 50 / 100 = 900。
    public int calculateRefund(int paidFee) {
        return paidFee * getRefundPercent() / 100;
    }

    // getLabel：訊息裡用的標籤，例如「CAMP-01 營隊「寒假程式營」」。
    public String getLabel() {
        return id + " " + getTypeName() + "「" + name + "」";
    }
}
