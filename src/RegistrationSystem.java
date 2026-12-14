// 社團活動報名系統
// 對應規格：US-1 報名（AC-1.1～1.7）、US-2 取消報名（AC-2.1～2.7）、US-3 查詢（AC-3.1～3.6）

import java.util.ArrayList;

// 類別：RegistrationSystem（報名系統）
// 意義：社團幹部使用的報名櫃台，管理「有哪些活動」與「所有報名紀錄」。
// 作用：提供報名、取消、查詢三個功能，並檢查規格裡的每一條規則。
//       它只透過 Activity 與 Participant 這兩個型態工作，所以新增活動種類或身分時，這個類別不必修改。
public class RegistrationSystem {
    // activities：所有活動。
    private final ArrayList<Activity> activities = new ArrayList<>();
    // registrations：所有報名紀錄，依報名先後排列。取消的紀錄也留著（R8）。
    private final ArrayList<Registration> registrations = new ArrayList<>();

    // addActivity：登記一場活動。參數型態是 Activity，所以 new Lecture、new Camp、new Trip 都能傳進來。
    public void addActivity(Activity activity) {
        activities.add(activity);
    }

    // indexOfActivity：用編號找活動在清單裡的位置，找不到回傳 -1。
    private int indexOfActivity(String activityId) {
        for (int i = 0; i < activities.size(); i++) {
            if (activities.get(i).getId().equals(activityId)) {
                return i;
            }
        }
        return -1;
    }

    // indexOfActiveRegistration：找「這個人報名這場活動、而且還沒取消」的紀錄，找不到回傳 -1。
    // 一定要檢查 isActive：已取消的紀錄還留在清單裡，不檢查的話會重複退費（AC-2.7）。
    private int indexOfActiveRegistration(Participant participant, String activityId) {
        for (int i = 0; i < registrations.size(); i++) {
            Registration registration = registrations.get(i);
            if (registration.isActive() && registration.isFor(participant, activityId)) {
                return i;
            }
        }
        return -1;
    }

    // countActiveRegistrations：這個人目前有幾筆有效報名（R2 的上限只算有效的）。
    public int countActiveRegistrations(Participant participant) {
        int count = 0;
        for (Registration registration : registrations) {
            if (registration.isActive()
                    && registration.getParticipant().getId().equals(participant.getId())) {
                count++;
            }
        }
        return count;
    }

    // getRemainingSeats：這場活動還剩幾個名額 = 名額 − 有效報名人數（R4）。呼叫前活動要存在。
    public int getRemainingSeats(String activityId) {
        Activity activity = activities.get(indexOfActivity(activityId));
        int taken = 0;
        for (Registration registration : registrations) {
            if (registration.isActive() && registration.getActivity().getId().equals(activityId)) {
                taken++;
            }
        }
        return activity.getCapacity() - taken;
    }

    // getActiveRegistrationCount：全部有效報名的筆數。驗收用它確認「被拒絕時資料沒有改變」（R7）。
    public int getActiveRegistrationCount() {
        int count = 0;
        for (Registration registration : registrations) {
            if (registration.isActive()) {
                count++;
            }
        }
        return count;
    }

    // register：幫某人報名某場活動。
    // 依 R5 的順序檢查，第一個不通過就拒絕並結束，不改變任何資料（R7）：
    //   1. 活動不存在       → 拒絕（AC-1.6）
    //   2. 已報名過這場     → 拒絕（AC-1.3）
    //   3. 活動額滿         → 拒絕（AC-1.4、AC-1.7）
    //   4. 已達個人報名上限 → 拒絕（AC-1.5）
    // 全部通過才計算金額、建立紀錄（AC-1.1、AC-1.2）。
    public RegistrationResult register(Participant participant, String activityId) {
        int index = indexOfActivity(activityId);
        if (index == -1) {
            return new RegistrationResult(false, "拒絕：查無活動 " + activityId, 0);
        }
        Activity activity = activities.get(index);
        if (indexOfActiveRegistration(participant, activityId) != -1) {
            return new RegistrationResult(false,
                    "拒絕：" + participant.getName() + " 已報名 " + activityId, 0);
        }
        if (getRemainingSeats(activityId) <= 0) {
            return new RegistrationResult(false, "拒絕：" + activityId + " 已額滿", 0);
        }
        if (countActiveRegistrations(participant) >= participant.getMaxActivities()) {
            return new RegistrationResult(false, "拒絕：" + participant.getName()
                    + " 已達報名上限 " + participant.getMaxActivities() + " 場", 0);
        }

        int fee = activity.calculateFee(participant);
        registrations.add(new Registration(activity, participant, fee));
        return new RegistrationResult(true, "成功：" + participant.getName() + " 報名 "
                + activity.getLabel() + "，應繳 " + fee + " 元", fee);
    }

    // cancel：登記某人取消某場活動，並計算退費。
    // 依 R6 的順序檢查：
    //   1. 活動不存在   → 拒絕（AC-2.5）
    //   2. 沒有有效報名 → 拒絕（AC-2.4；已經取消過的也算沒有報名，AC-2.7）
    // 通過後依活動種類算退費（AC-2.1～2.3），把紀錄標成已取消，名額自然釋出。
    public RegistrationResult cancel(Participant participant, String activityId) {
        if (indexOfActivity(activityId) == -1) {
            return new RegistrationResult(false, "拒絕：查無活動 " + activityId, 0);
        }
        int index = indexOfActiveRegistration(participant, activityId);
        if (index == -1) {
            return new RegistrationResult(false,
                    "拒絕：" + participant.getName() + " 沒有報名 " + activityId, 0);
        }

        Registration registration = registrations.get(index);
        int refund = registration.getActivity().calculateRefund(registration.getPaidFee());
        registration.cancel(refund);
        return new RegistrationResult(true, "成功：" + participant.getName() + " 取消 "
                + activityId + "，退費 " + refund + " 元", refund);
    }

    // listLines（傳活動編號）：這場活動的名單，只列有效報名，依報名先後（AC-3.1、AC-3.6、R8）。
    // 活動不存在時回傳拒絕訊息（AC-3.4）；沒有人報名時回傳「<編號> 目前沒有報名紀錄」（AC-3.3）。
    public ArrayList<String> listLines(String activityId) {
        ArrayList<String> lines = new ArrayList<>();
        if (indexOfActivity(activityId) == -1) {
            lines.add("拒絕：查無活動 " + activityId);
            return lines;
        }
        for (Registration registration : registrations) {
            if (registration.isActive() && registration.getActivity().getId().equals(activityId)) {
                lines.add(formatLine(registration));
            }
        }
        if (lines.isEmpty()) {
            lines.add(activityId + " 目前沒有報名紀錄");
        }
        return lines;
    }

    // listLines（傳報名者）：和上一個方法同名、參數型態不同，這就是第 10 週學的「過載」。
    // 列出這個人的所有報名，包含已取消的，依報名先後（AC-3.2、AC-3.5、R8）。
    public ArrayList<String> listLines(Participant participant) {
        ArrayList<String> lines = new ArrayList<>();
        for (Registration registration : registrations) {
            if (registration.getParticipant().getId().equals(participant.getId())) {
                lines.add(formatLine(registration));
            }
        }
        if (lines.isEmpty()) {
            lines.add(participant.getName() + " 目前沒有報名紀錄");
        }
        return lines;
    }

    // printList（兩個過載版本）：把對應的 listLines 逐行印出。
    public void printList(String activityId) {
        printLines(listLines(activityId));
    }

    public void printList(Participant participant) {
        printLines(listLines(participant));
    }

    // formatLine：把一筆紀錄排成規格第 4 節的一行格式。
    // 有效：「CAMP-01 營隊「寒假程式營」｜王小明（社員）｜實付 1800 元」
    // 已取消：「CAMP-01 營隊「寒假程式營」｜王小明（社員）｜已取消，退費 900 元」
    private String formatLine(Registration registration) {
        Participant participant = registration.getParticipant();
        String head = registration.getActivity().getLabel() + "｜" + participant.getName()
                + "（" + participant.getTypeName() + "）｜";
        if (registration.isActive()) {
            return head + "實付 " + registration.getPaidFee() + " 元";
        }
        return head + "已取消，退費 " + registration.getRefund() + " 元";
    }

    private void printLines(ArrayList<String> lines) {
        for (String line : lines) {
            System.out.println(line);
        }
    }
}
