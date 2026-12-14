// 社團活動報名系統

// 類別：DemoScenario（展示用情境）
// 意義：報告時現場執行的一段故事，把報名、取消、查詢各示範一次。
// 作用：和 AcceptanceCheck 不同，這裡不判斷 PASS／FAIL，只印出系統的回覆給大家看。
public class DemoScenario {
    public static void main(String[] args) {
        RegistrationSystem system = new RegistrationSystem();
        system.addActivity(new Lecture("TALK-01", "AI 入門講座", 30));
        system.addActivity(new Camp("CAMP-01", "寒假程式營", 2));
        system.addActivity(new Trip("TRIP-01", "陽明山踏青", 1));

        Participant ming = new ClubMember("M001", "王小明");
        Participant mei = new ClubMember("M002", "林小美");
        Participant hua = new Guest("G001", "李小華");

        System.out.println("--- 報名 ---");
        System.out.println(system.register(ming, "CAMP-01").getMessage());
        System.out.println(system.register(hua, "CAMP-01").getMessage());
        System.out.println(system.register(mei, "CAMP-01").getMessage());
        System.out.println(system.register(hua, "TALK-01").getMessage());
        System.out.println(system.register(ming, "TRIP-01").getMessage());

        System.out.println("--- 取消 ---");
        System.out.println(system.cancel(ming, "CAMP-01").getMessage());
        System.out.println(system.cancel(ming, "CAMP-01").getMessage());
        System.out.println(system.register(mei, "CAMP-01").getMessage());

        System.out.println("--- 查詢 CAMP-01 名單 ---");
        system.printList("CAMP-01");
        System.out.println("--- 查詢王小明 ---");
        system.printList(ming);
    }
}
