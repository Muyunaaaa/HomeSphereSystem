package UI.Terminal;

import exception.InvalidMenuOptionException;
import model.HomeSphereSystem;
import model.User;
import service.MemberManageService;

public class MemberManageMenu extends Menu {
    MemberManageService memberManageService = new MemberManageService();
    @Override
    public void display() {
        StringBuilder sb  = new StringBuilder();
        sb.append("=== 成员管理 ===\n");
        sb.append("1. 添加成员\n");
        sb.append("2. 删除成员\n");
        sb.append("3. 列出所有成员\n");
        sb.append("4. 返回上级\n");
        sb.append("请选择操作：");
        System.out.print(sb);
    }

    @Override
    public void select(HomeSphereSystem homeSphereSystem, String option) {
        switch (option){
            case "1" -> {
                System.out.println(" ");
                System.out.print("输入用户名: ");
                String username = scanner.nextLine();
                System.out.print("输入密码: ");
                String password = scanner.nextLine();
                System.out.print("输入邮箱:");
                String email = scanner.nextLine();
                int newUserId = 1;
                for(User u : homeSphereSystem.getHousehold().getUsers()){
                    if(u.getUserId() != newUserId) break;
                    newUserId++;
                }
                User newUser = new User(newUserId,username,password,username,email);
                boolean success = memberManageService.addMember(homeSphereSystem,newUser);
                if (success) {
                    System.out.println("用户添加成功！");
                    System.out.println("");
                    nextMenu = this;
                } else {
                    System.out.println("用户添加失败");
                    System.out.println("");
                    nextMenu = this;
                }
            }
            case "2" -> {
                System.out.println(" ");
                System.out.print("输入要删除用户的ID: ");
                int id = Integer.parseInt(scanner.nextLine());
                User userToRemove = homeSphereSystem.getHousehold().findUserById(id);
                boolean success = memberManageService.removeMember(homeSphereSystem,userToRemove);
                if (success) {
                    System.out.println("用户删除成功！");
                    System.out.println("");
                    nextMenu = this;
                } else {
                    nextMenu = this;
                }
            }
            case "3" -> {
                System.out.println(" ");
                memberManageService.listMembers(homeSphereSystem);
                nextMenu = this;
            }
            case "4" -> {
                System.out.println(" ");
                nextMenu = new MainMenu();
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
