package UI.Graphic.Dialog;

import Formatter.HtmlRunningLogFormatter;
import Formatter.JsonRunningLogFormatter;
import Formatter.XmlRunningLogFormatter;
import model.Device;
import model.HomeSphereSystem;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class LookUpRunningLogsDialog {
    public static void showLookUpRunningLogsDialog(Component parent) {
        // 创建主窗口面板
        JPanel panel = new JPanel(new BorderLayout(10, 10));

        JLabel titleLabel = new JLabel("请选择一种格式打印日志");
        titleLabel.setFont(new Font("Microsoft YaHei", Font.BOLD, 18));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);

        panel.add(titleLabel, BorderLayout.NORTH);

        // 上方按钮面板
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnJson = new JButton("Json");
        JButton btnHtml = new JButton("Html");
        JButton btnXml = new JButton("Xml");

        buttonPanel.add(btnJson);
        buttonPanel.add(btnHtml);
        buttonPanel.add(btnXml);
        panel.add(buttonPanel, BorderLayout.CENTER);

        // 文本区域显示日志
        JTextArea logArea = new JTextArea(25, 60);
        logArea.setEditable(false);
        logArea.setTabSize(2);
        JScrollPane scrollPane = new JScrollPane(logArea);
        panel.add(scrollPane, BorderLayout.SOUTH);

        // 获取所有设备
        List<Device> devices = HomeSphereSystem.getInstance().getHousehold().getDevices();

        // 按钮动作
        btnJson.addActionListener(e -> {
            logArea.setText(new JsonRunningLogFormatter().format(HomeSphereSystem.getInstance().getHousehold()));
        });

        btnHtml.addActionListener(e -> {
            logArea.setText(new HtmlRunningLogFormatter().format(HomeSphereSystem.getInstance().getHousehold()));
        });

        btnXml.addActionListener(e -> {
            logArea.setText(new XmlRunningLogFormatter().format(HomeSphereSystem.getInstance().getHousehold()));
        });

        // 显示对话框
        JOptionPane.showMessageDialog(parent, panel, "运行日志查看",
                JOptionPane.PLAIN_MESSAGE, null);
    }
}
