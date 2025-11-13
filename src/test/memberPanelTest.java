package test;

import UI.Graphic.Panel.MemberPanel;
import model.HomeSphereSystem;
import model.User;
import service.FileService;
import service.MemberManageService;

import javax.swing.*;

public class memberPanelTest {
    public static void main(String[] args) {
        try {
            // 准备测试数据
            FileService fileService = new FileService("src/data/household.dat");
            fileService.loadAllObjects();
            User Muyunaaaa = new User(2, "Muyunaaaa", "mypassword","485840404@qq.com",false);
            MemberManageService memberManageService = new MemberManageService();
            memberManageService.addMember(HomeSphereSystem.getInstance(), Muyunaaaa);
            // 在事件调度线程中创建 GUI
            SwingUtilities.invokeLater(() -> {
                JFrame frame = new JFrame("成员管理测试");
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.setSize(500, 400);
                frame.setLocationRelativeTo(null);

                // 添加你的成员管理面板
                MemberPanel panel = new MemberPanel();
                frame.add(panel);

                frame.setVisible(true);
            });
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
