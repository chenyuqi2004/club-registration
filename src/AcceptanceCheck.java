// 社團活動報名系統
// 對應規格：spec.md 的全部驗收條件（AC）。每個 acXX 方法對應一條 AC。

import java.util.ArrayList;

// 類別：AcceptanceCheck（驗收檢查程式）
// 意義：把 spec.md 的每一條 AC 寫成一段檢查，執行後逐條印出 PASS 或 FAIL，最後印出通過幾條。
// 作用：程式改過之後，重新執行這支程式，看全部 AC 是否仍然 PASS。
//       每條 AC 的「前提／操作／預期」對應方法裡的三段；預期寫成一個 true／false 條件。
// 注意：每條 AC 都建立一個全新的 RegistrationSystem，讓每條檢查互不影響。
public class AcceptanceCheck {
    private static int passed = 0;
    private static int total = 0;

    // 驗收用人員（spec.md 第 3 節）。
    private static final Participant MING = new ClubMember("M001", "王小明");
    private static final Participant MEI = new ClubMember("M002", "林小美");
    private static final Participant HUA = new Guest("G001", "李小華");

    public static void main(String[] args) {
        System.out.println("=== 社團活動報名系統 驗收檢查（spec v1.0）===");
        ac11();
        ac12();
        ac13();
        ac14();
        ac15();
        ac16();
        ac17();
        ac21();
        ac22();
        ac23();
        ac24();
        ac25();
        ac26();
        ac27();
        ac31();
        ac32();
        ac33();
        ac34();
        ac35();
        ac36();
        System.out.println("=== 通過 " + passed + " / " + total + " 條 ===");
    }

    // check：記錄一條 AC 的結果。condition 為 true 印 PASS，否則印 FAIL。
    private static void check(String acId, String description, boolean condition) {
        total++;
        if (condition) {
            passed++;
            System.out.println("PASS " + acId + " " + description);
        } else {
            System.out.println("FAIL " + acId + " " + description);
        }
    }

    // newSystem：建立驗收用的標準活動清單（spec.md 第 3 節）。
    private static RegistrationSystem newSystem() {
        RegistrationSystem system = new RegistrationSystem();
        system.addActivity(new Lecture("TALK-01", "AI 入門講座", 30));
        system.addActivity(new Lecture("TALK-02", "履歷健診", 30));
        system.addActivity(new Camp("CAMP-01", "寒假程式營", 2));
        system.addActivity(new Trip("TRIP-01", "陽明山踏青", 1));
        return system;
    }

    // linesEqual：比對查詢結果和預期的每一行是否完全相同（行數也要相同）。
    private static boolean linesEqual(ArrayList<String> actual, String[] expected) {
        if (actual.size() != expected.length) {
            return false;
        }
        for (int i = 0; i < expected.length; i++) {
            if (!actual.get(i).equals(expected[i])) {
                return false;
            }
        }
        return true;
    }

    // ===== US-1 報名 =====

    // AC-1.1：社員報名營隊，打 9 折應繳 1800 元，名額少 1。
    private static void ac11() {
        RegistrationSystem system = newSystem();
        RegistrationResult result = system.register(MING, "CAMP-01");
        check("AC-1.1", "社員報名營隊應繳1800元，剩餘名額1",
                result.isSuccess()
                        && result.getMessage().equals("成功：王小明 報名 CAMP-01 營隊「寒假程式營」，應繳 1800 元")
                        && result.getAmount() == 1800
                        && system.getRemainingSeats("CAMP-01") == 1);
    }

    // AC-1.2：非社員報名營隊，原價 2000 元。
    private static void ac12() {
        RegistrationSystem system = newSystem();
        RegistrationResult result = system.register(HUA, "CAMP-01");
        check("AC-1.2", "非社員報名營隊應繳2000元",
                result.isSuccess()
                        && result.getMessage().equals("成功：李小華 報名 CAMP-01 營隊「寒假程式營」，應繳 2000 元")
                        && result.getAmount() == 2000);
    }

    // AC-1.3：重複報名同一場被拒絕，報名筆數不變。
    private static void ac13() {
        RegistrationSystem system = newSystem();
        system.register(MING, "TALK-01");
        RegistrationResult result = system.register(MING, "TALK-01");
        check("AC-1.3", "重複報名被拒絕",
                !result.isSuccess()
                        && result.getMessage().equals("拒絕：王小明 已報名 TALK-01")
                        && system.getActiveRegistrationCount() == 1);
    }

    // AC-1.4：活動額滿被拒絕，報名筆數不變。
    private static void ac14() {
        RegistrationSystem system = newSystem();
        system.register(MING, "TRIP-01");
        RegistrationResult result = system.register(MEI, "TRIP-01");
        check("AC-1.4", "額滿被拒絕",
                !result.isSuccess()
                        && result.getMessage().equals("拒絕：TRIP-01 已額滿")
                        && system.getActiveRegistrationCount() == 1);
    }

    // AC-1.5：社員第 3 場成功、第 4 場被拒絕；非社員第 2 場被拒絕。
    private static void ac15() {
        RegistrationSystem system = newSystem();
        system.register(MING, "TALK-01");
        system.register(MING, "TALK-02");
        system.register(HUA, "TALK-01");
        RegistrationResult third = system.register(MING, "CAMP-01");
        RegistrationResult fourth = system.register(MING, "TRIP-01");
        RegistrationResult guestSecond = system.register(HUA, "TALK-02");
        check("AC-1.5", "社員上限3場、非社員上限1場",
                third.isSuccess()
                        && !fourth.isSuccess()
                        && fourth.getMessage().equals("拒絕：王小明 已達報名上限 3 場")
                        && !guestSecond.isSuccess()
                        && guestSecond.getMessage().equals("拒絕：李小華 已達報名上限 1 場")
                        && system.getActiveRegistrationCount() == 4);
    }

    // AC-1.6：活動不存在被拒絕。
    private static void ac16() {
        RegistrationSystem system = newSystem();
        RegistrationResult result = system.register(MING, "XX-99");
        check("AC-1.6", "查無活動被拒絕",
                !result.isSuccess()
                        && result.getMessage().equals("拒絕：查無活動 XX-99")
                        && system.getActiveRegistrationCount() == 0);
    }

    // AC-1.7：同時額滿又達上限，依 R5 先回報額滿。
    private static void ac17() {
        RegistrationSystem system = newSystem();
        system.register(HUA, "TALK-01");
        system.register(MING, "TRIP-01");
        RegistrationResult result = system.register(HUA, "TRIP-01");
        check("AC-1.7", "同時額滿與達上限時，依檢查順序回報「已額滿」",
                !result.isSuccess()
                        && result.getMessage().equals("拒絕：TRIP-01 已額滿"));
    }

    // ===== US-2 取消報名 =====

    // AC-2.1：取消營隊退 50%，名額恢復。
    private static void ac21() {
        RegistrationSystem system = newSystem();
        system.register(MING, "CAMP-01");
        RegistrationResult result = system.cancel(MING, "CAMP-01");
        check("AC-2.1", "取消營隊退費900元，名額恢復為2",
                result.isSuccess()
                        && result.getMessage().equals("成功：王小明 取消 CAMP-01，退費 900 元")
                        && result.getAmount() == 900
                        && system.getRemainingSeats("CAMP-01") == 2);
    }

    // AC-2.2：取消講座全額退費。
    private static void ac22() {
        RegistrationSystem system = newSystem();
        system.register(MING, "TALK-01");
        RegistrationResult result = system.cancel(MING, "TALK-01");
        check("AC-2.2", "取消講座全額退費90元",
                result.isSuccess()
                        && result.getMessage().equals("成功：王小明 取消 TALK-01，退費 90 元"));
    }

    // AC-2.3：取消出遊不退費，但名額釋出。
    private static void ac23() {
        RegistrationSystem system = newSystem();
        system.register(HUA, "TRIP-01");
        RegistrationResult result = system.cancel(HUA, "TRIP-01");
        RegistrationResult another = system.register(MEI, "TRIP-01");
        check("AC-2.3", "取消出遊退費0元，名額可再被報名",
                result.isSuccess()
                        && result.getMessage().equals("成功：李小華 取消 TRIP-01，退費 0 元")
                        && another.isSuccess());
    }

    // AC-2.4：沒有報名卻取消，被拒絕。
    private static void ac24() {
        RegistrationSystem system = newSystem();
        RegistrationResult result = system.cancel(MING, "TALK-01");
        check("AC-2.4", "沒有報名不能取消",
                !result.isSuccess()
                        && result.getMessage().equals("拒絕：王小明 沒有報名 TALK-01"));
    }

    // AC-2.5：取消不存在的活動，被拒絕。
    private static void ac25() {
        RegistrationSystem system = newSystem();
        RegistrationResult result = system.cancel(MING, "XX-99");
        check("AC-2.5", "取消時查無活動被拒絕",
                !result.isSuccess()
                        && result.getMessage().equals("拒絕：查無活動 XX-99"));
    }

    // AC-2.6：已取消的報名不算入上限。
    private static void ac26() {
        RegistrationSystem system = newSystem();
        system.register(HUA, "TALK-01");
        system.cancel(HUA, "TALK-01");
        RegistrationResult result = system.register(HUA, "CAMP-01");
        check("AC-2.6", "非社員取消後可再報名另一場",
                result.isSuccess() && result.getAmount() == 2000);
    }

    // AC-2.7：同一場取消兩次，第二次被拒絕，不會再退費。
    private static void ac27() {
        RegistrationSystem system = newSystem();
        system.register(MING, "CAMP-01");
        system.cancel(MING, "CAMP-01");
        RegistrationResult result = system.cancel(MING, "CAMP-01");
        check("AC-2.7", "重複取消被拒絕，不會退兩次費",
                !result.isSuccess()
                        && result.getMessage().equals("拒絕：王小明 沒有報名 CAMP-01")
                        && result.getAmount() == 0
                        && linesEqual(system.listLines(MING), new String[] {
                            "CAMP-01 營隊「寒假程式營」｜王小明（社員）｜已取消，退費 900 元"
                        }));
    }

    // ===== US-3 查詢 =====

    // AC-3.1：活動名單依報名先後。
    private static void ac31() {
        RegistrationSystem system = newSystem();
        system.register(MING, "CAMP-01");
        system.register(HUA, "CAMP-01");
        check("AC-3.1", "活動名單依報名先後兩行",
                linesEqual(system.listLines("CAMP-01"), new String[] {
                    "CAMP-01 營隊「寒假程式營」｜王小明（社員）｜實付 1800 元",
                    "CAMP-01 營隊「寒假程式營」｜李小華（非社員）｜實付 2000 元"
                }));
    }

    // AC-3.2：查詢某人只列他的報名。
    private static void ac32() {
        RegistrationSystem system = newSystem();
        system.register(MING, "TALK-01");
        system.register(MING, "CAMP-01");
        system.register(HUA, "TRIP-01");
        check("AC-3.2", "查詢王小明只列他的兩行",
                linesEqual(system.listLines(MING), new String[] {
                    "TALK-01 講座「AI 入門講座」｜王小明（社員）｜實付 90 元",
                    "CAMP-01 營隊「寒假程式營」｜王小明（社員）｜實付 1800 元"
                }));
    }

    // AC-3.3：沒有任何報名時的訊息。
    private static void ac33() {
        RegistrationSystem system = newSystem();
        check("AC-3.3", "沒有報名時顯示「目前沒有報名紀錄」",
                linesEqual(system.listLines("TALK-01"), new String[] {"TALK-01 目前沒有報名紀錄"})
                        && linesEqual(system.listLines(MING), new String[] {"王小明 目前沒有報名紀錄"}));
    }

    // AC-3.4：查詢不存在的活動。
    private static void ac34() {
        RegistrationSystem system = newSystem();
        check("AC-3.4", "查詢不存在的活動被拒絕",
                linesEqual(system.listLines("XX-99"), new String[] {"拒絕：查無活動 XX-99"}));
    }

    // AC-3.5：查詢某人時列出已取消的報名。
    private static void ac35() {
        RegistrationSystem system = newSystem();
        system.register(MING, "TALK-01");
        system.cancel(MING, "TALK-01");
        system.register(MING, "CAMP-01");
        check("AC-3.5", "查詢某人時列出已取消的報名與退費",
                linesEqual(system.listLines(MING), new String[] {
                    "TALK-01 講座「AI 入門講座」｜王小明（社員）｜已取消，退費 90 元",
                    "CAMP-01 營隊「寒假程式營」｜王小明（社員）｜實付 1800 元"
                }));
    }

    // AC-3.6：取消後重新報名排在最後；活動名單不列已取消的紀錄。
    private static void ac36() {
        RegistrationSystem system = newSystem();
        system.register(MING, "CAMP-01");
        system.register(HUA, "CAMP-01");
        system.cancel(MING, "CAMP-01");
        system.register(MING, "CAMP-01");
        check("AC-3.6", "重新報名排在名單最後，名單不列已取消",
                linesEqual(system.listLines("CAMP-01"), new String[] {
                    "CAMP-01 營隊「寒假程式營」｜李小華（非社員）｜實付 2000 元",
                    "CAMP-01 營隊「寒假程式營」｜王小明（社員）｜實付 1800 元"
                }));
    }
}
