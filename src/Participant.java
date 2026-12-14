// 社團活動報名系統
// 對應規格：R2（折扣與上限依身分不同）

// 介面：Participant（報名者）
// 意義：可以報名活動的人。社員和非社員都是報名者。
// 作用：報名系統只需要知道「你是誰、打幾折、最多能報幾場」，不需要知道你是哪一種身分。
//       社員和非社員沒有共同的程式碼要繼承，只是都要回答這幾個問題，所以用介面（同第 9 週的秤重範例）。
public interface Participant {
    // getId：人員編號，系統用編號判斷是不是同一個人。
    String getId();

    String getName();

    // getTypeName：身分名稱，「社員」或「非社員」。
    String getTypeName();

    // getDiscountPercent：付原價的幾 %。90 代表打 9 折，100 代表原價。
    int getDiscountPercent();

    // getMaxActivities：同時最多可以報名幾場（只算有效的報名）。
    int getMaxActivities();
}
