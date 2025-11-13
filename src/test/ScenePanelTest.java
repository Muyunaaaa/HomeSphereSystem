package test;

import UI.Graphic.Panel.DevicePanel;
import UI.Graphic.Panel.ScenePanel;
import service.FileService;

import javax.swing.*;

public class ScenePanelTest {
    public static void main(String[] args) {
        try {
            // 准备测试数据
            FileService fileService = new FileService("src/data/household.dat");
            fileService.loadAllObjects();
            // 在事件调度线程中创建 GUI
            SwingUtilities.invokeLater(() -> {
                JFrame frame = new JFrame("场景管理测试");
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.setSize(500, 400);
                frame.setLocationRelativeTo(null);

                // 添加你的成员管理面板
                ScenePanel scenePanel = new ScenePanel();
                frame.add(scenePanel);

                frame.setVisible(true);
            });
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
