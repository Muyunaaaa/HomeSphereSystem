package UI.Terminal;

import exception.InvalidMenuOptionException;
import exception.InvalidUserException;
import model.HomeSphereSystem;
import service.LogService;

public class LogMenu extends Menu {
    private LogService logService = new LogService();
    @Override
    public void display() {
        StringBuilder sb  = new StringBuilder();
        sb.append("=== 智能家居管理系统 ===\n");
        sb.append("1. 用户登录\n");
        sb.append("2. 退出系统\n");
        sb.append("请选择操作：");
        System.out.print(sb);
    }

    @Override
    public void select(HomeSphereSystem homeSphereSystem, String option) throws Exception{
        try{
        switch (option){
            case "1" -> {
                System.out.println(" ");
                System.out.print("请输入用户名: ");
                String username = scanner.nextLine();
                System.out.print("请输入密码: ");
                String password = scanner.nextLine();
                boolean success = logService.log(homeSphereSystem,username, password);
                if (success) {
                    System.out.println("User logged in！");
                    System.out.println("");
                    nextMenu = new MainMenu();
                } else {
                    System.out.println("登陆失败，用户名或密码错误");
                    System.out.println("");
                    nextMenu = this;
                }
            }
            case "2" -> {
                System.out.println(" ");
                System.out.println("成功退出系统，再见!");
                System.out.println("");
                nextMenu = null;
            }
            default -> {
                System.out.println(" ");
                System.out.println("无效选择，请重新输入。");
                System.out.println("");
                nextMenu = this;
                throw new InvalidMenuOptionException("无效菜单选项");
            }
        }}catch (InvalidUserException e){
            throw e;
        }
    }
}
