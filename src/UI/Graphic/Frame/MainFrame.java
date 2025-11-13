package UI.Graphic.Frame;

import UI.Graphic.Panel.MainPanel;
import model.HomeSphereSystem;
import model.Household;

import javax.swing.*;

public class MainFrame extends JFrame {
    int counter = 0;
    public MainFrame() {
        setTitle("智慧家居管理系统V4.0");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 800);           // 根据需要调整大小
        setLocationRelativeTo(null);   // 居中显示

        //初始化默认系统
        if(counter == 0) {
            Household household = new Household();
            HomeSphereSystem.getInstance().setHousehold(household);
            counter++;
        }

        // 添加主面板
        MainPanel mainPanel = new MainPanel();
        setContentPane(mainPanel);

        setVisible(true);
    }
}
