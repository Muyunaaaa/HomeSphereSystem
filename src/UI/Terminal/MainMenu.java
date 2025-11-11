package UI.Terminal;

import exception.InvalidMenuOptionException;
import model.HomeSphereSystem;

public class MainMenu extends Menu {
    @Override
    public void display() {
        StringBuilder sb  = new StringBuilder();
        sb.append("=== 家庭管理菜单 ===\n");
        sb.append("1. 管理家庭成员\n");
        sb.append("2. 管理房间设备\n");
        sb.append("3. 智能场景管理\n");
        sb.append("4. 日志能耗管理\n");
        sb.append("5. 退出登录\n");
        sb.append("请选择操作：");
        System.out.print(sb);
    }

    @Override
    public void select(HomeSphereSystem homeSphereSystem, String option) {
        switch (option){
            case "1" -> {
                System.out.println(" ");
                nextMenu = new MemberManageMenu();
            }
            case "2" -> {
                System.out.println(" ");
                nextMenu = new HouseholdDeviceManagerMenu();
            }
            case "3" -> {
                System.out.println(" ");
                nextMenu = new SceneMenu();
            }
            case "4" -> {
                System.out.println(" ");
                nextMenu = new RunninglogEnergyManagerMenu();
            }
            case "5" -> {
                System.out.println(" ");
                System.out.println("成功退出登录!");
                System.out.println("");
                nextMenu = new LogMenu();
            }
            default -> {
                System.out.println(" ");
                System.out.println("无效选择，请重新输入。");
                System.out.println("");
                nextMenu = this;
                throw new InvalidMenuOptionException("无效菜单选项");
            }
        }
    }
}
