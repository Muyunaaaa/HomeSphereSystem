package UI.Graphic.Panel;

import UI.Graphic.Frame.LoginFrame;
import service.FileService;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.io.File;

public class MainPanel extends JPanel {
    private DevicePanel devicePanel;
    private EnergyReportingPanel energyPanel;
    private MemberPanel memberPanel;
    private ScenePanel scenePanel;

    public MainPanel() {

        setLayout(new BorderLayout(10, 10));
        setBorder(new EmptyBorder(10, 10, 10, 10)); // 全局边距

        // ---------- 顶部：加载按钮 + 标题 + 退出登录按钮 ----------
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.X_AXIS));
        topPanel.setBorder(new EmptyBorder(5, 10, 5, 10));
        topPanel.setBackground(new Color(240, 240, 240));

        JButton loadButton = new JButton("加载本地文件");
        loadButton.setBackground(new Color(0x4CAF50));
        loadButton.setForeground(Color.WHITE);
        loadButton.setFocusPainted(false);

        JLabel titleLabel = new JLabel("智慧家居管理系统", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Microsoft YaHei", Font.BOLD, 20));

        JButton logoutButton = new JButton("退出登录");
        logoutButton.setBackground(new Color(0xF44336));
        logoutButton.setForeground(Color.WHITE);
        logoutButton.setFocusPainted(false);

        // 点击退出登录：关闭 MainFrame，显示 LoginFrame
        logoutButton.addActionListener(e -> {
            SwingUtilities.invokeLater(() -> new LoginFrame().setVisible(true));
            SwingUtilities.getWindowAncestor(this).dispose();
        });

        topPanel.add(loadButton);
        topPanel.add(Box.createHorizontalGlue());
        topPanel.add(titleLabel);
        topPanel.add(Box.createHorizontalGlue());
        topPanel.add(logoutButton);

        add(topPanel, BorderLayout.NORTH);

        // ---------- 子面板初始化 ----------
        devicePanel = new DevicePanel();
        memberPanel = new MemberPanel();
        scenePanel = new ScenePanel();
        energyPanel = new EnergyReportingPanel();

        devicePanel.setBorder(new TitledBorder("设备管理"));
        memberPanel.setBorder(new TitledBorder("成员管理"));
        scenePanel.setBorder(new TitledBorder("场景管理"));
        energyPanel.setBorder(new TitledBorder("能耗报告"));

        // 左侧面板（成员 + 设备）
        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.add(memberPanel);
        leftPanel.add(Box.createVerticalStrut(10));
        leftPanel.add(devicePanel);

        // 右侧面板（场景 + 能耗）
        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));
        rightPanel.add(scenePanel);
        rightPanel.add(Box.createVerticalStrut(10));
        rightPanel.add(energyPanel);

        // 左右分栏
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, leftPanel, rightPanel);
        splitPane.setResizeWeight(0.5);
        splitPane.setDividerSize(5);
        add(splitPane, BorderLayout.CENTER);

        // ---------- 加载文件按钮事件 ----------
        loadButton.addActionListener(e -> {
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setFileSelectionMode(JFileChooser.FILES_ONLY);
            fileChooser.setFileFilter(new javax.swing.filechooser.FileFilter() {
                @Override
                public boolean accept(File f) {
                    return f.isDirectory() || f.getName().toLowerCase().endsWith(".dat");
                }

                @Override
                public String getDescription() {
                    return "DAT 文件 (*.dat)";
                }
            });

            int result = fileChooser.showOpenDialog(this);
            if (result == JFileChooser.APPROVE_OPTION) {
                File selectedFile = fileChooser.getSelectedFile();
                try {
                    FileService fileService = new FileService(selectedFile.getAbsolutePath());
                    fileService.loadAllObjects();

                    // 刷新各个面板
                    devicePanel.refreshTable();
                    memberPanel.refreshTable();
                    scenePanel.refreshTable();

                    JOptionPane.showMessageDialog(this, "文件加载成功！", "提示", JOptionPane.INFORMATION_MESSAGE);
                } catch (Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(this, "文件加载失败：" + ex.getMessage(),
                            "错误", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }
}
