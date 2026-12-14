// 社團活動報名系統
// 對應規格：R6（取消後可重新報名）、R8（已取消的報名保留紀錄）

// 類別：Registration（一筆報名紀錄）
// 意義：「誰、報了哪場活動、付了多少錢、有沒有取消、退了多少」。
// 作用：取消時不刪除紀錄，只把它標成已取消並記下退費（R8），查詢某人時才能列出已取消的報名。
//       同一個人取消後重新報名，會建立一筆新的紀錄，所以排在最後（R6）。
public class Registration {
    private final Activity activity;
    private final Participant participant;
    private final int paidFee;
    private boolean cancelled;
    private int refund;

    public Registration(Activity activity, Participant participant, int paidFee) {
        this.activity = activity;
        this.participant = participant;
        this.paidFee = paidFee;
        this.cancelled = false;
        this.refund = 0;
    }

    public Activity getActivity() {
        return activity;
    }

    public Participant getParticipant() {
        return participant;
    }

    public int getPaidFee() {
        return paidFee;
    }

    public int getRefund() {
        return refund;
    }

    // isActive：還沒取消的報名才是「有效報名」，才算名額和個人上限。
    public boolean isActive() {
        return !cancelled;
    }

    // cancel：把這筆報名標成已取消，並記下退費金額。
    public void cancel(int refundAmount) {
        cancelled = true;
        refund = refundAmount;
    }

    // isFor：這筆紀錄是不是「這個人報名這場活動」。用編號比對。
    public boolean isFor(Participant someone, String activityId) {
        return participant.getId().equals(someone.getId())
                && activity.getId().equals(activityId);
    }
}
