// 社團活動報名系統

// 類別：RegistrationResult（操作結果）
// 意義：報名或取消做完之後的回覆。
// 作用：一次帶回三件事：成功或拒絕、要顯示的訊息、金額（報名是應繳金額，取消是退費金額，拒絕時是 0）。
//       驗收程式就是檢查這三個值對不對。
public class RegistrationResult {
    private final boolean success;
    private final String message;
    private final int amount;

    public RegistrationResult(boolean success, String message, int amount) {
        this.success = success;
        this.message = message;
        this.amount = amount;
    }

    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }

    public int getAmount() {
        return amount;
    }
}
