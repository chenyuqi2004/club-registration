// 社團活動報名系統
// 對應規格：R6（取消後可重新報名）、R8（取消後刪除紀錄）

// 類別：Registration（一筆報名紀錄）
// 意義：「誰、報了哪場活動、付了多少錢」。
// 作用：清單裡的每一筆都是有效報名。取消時由 RegistrationSystem 把整筆紀錄從清單刪除（R8）。
//       同一個人取消後重新報名，會建立一筆新的紀錄，加在清單最後（R6）。
public class Registration {
    private final Activity activity;
    private final Participant participant;
    private final int paidFee;

    public Registration(Activity activity, Participant participant, int paidFee) {
        this.activity = activity;
        this.participant = participant;
        this.paidFee = paidFee;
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

    // isFor：這筆紀錄是不是「這個人報名這場活動」。用編號比對。
    public boolean isFor(Participant someone, String activityId) {
        return participant.getId().equals(someone.getId())
                && activity.getId().equals(activityId);
    }
}
