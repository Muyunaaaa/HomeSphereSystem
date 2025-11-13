package UI.Graphic.Frame;

import UI.Graphic.Action.LoginAction;
import model.User;
import service.LogService;
import util.UI.UIUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginFrame extends javax.swing.JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private JButton exitButton;
    private LogService logService;

    public LoginFrame() {
        //整体框架设置
        //UIUtils.setGlobalFont(new Font("Microsoft YaHei", Font.BOLD, 18));
        logService = new LogService();
        setTitle("智能家居管理系统V4.0");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        //setLayout(null);

        //创建主面板
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(Color.WHITE);

        //创建按钮box面板
        JPanel buttonPanel = new JPanel(new GridLayout(1, 2, 10, 0)); // 1行2列，间距10
        buttonPanel.setBackground(Color.WHITE);

        //标题
        JLabel titleLabel = new JLabel("欢迎登录智能家居管理系统V4.0");
        titleLabel.setFont(new Font("Microsoft YaHei", Font.BOLD, 18));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        mainPanel.add(titleLabel, gbc);

        //用户名
        //文本“用户名”
        gbc.gridwidth = 1;
        gbc.gridy++;
        mainPanel.add(new JLabel("用户名"), gbc);
        //输入框
        usernameField = new JTextField(20);
        gbc.gridx = 1;
        mainPanel.add(usernameField, gbc);

        //密码
        //文本“密码”
        gbc.gridx = 0;
        gbc.gridy++;
        mainPanel.add(new JLabel("密码"), gbc);
        //输入框
        passwordField = new JPasswordField(20);
        gbc.gridx = 1;
        mainPanel.add(passwordField, gbc);

        //按钮
        // 登录按钮
        loginButton = UIUtils.createBoardlessButton("登录", new Color(200, 230, 255));
        UIUtils.addHoverEffect(loginButton, new Color(183, 193, 185), new Color(224, 229, 232));
//        gbc.gridx = 0;
//        gbc.gridy++;
//        gbc.gridwidth = 1;
//        gbc.weightx = 0.5;
//        gbc.fill = GridBagConstraints.HORIZONTAL;
        buttonPanel.add(loginButton);

        // 退出按钮
        exitButton = UIUtils.createBoardlessButton("退出", new Color(200, 230, 255));
        UIUtils.addHoverEffect(exitButton, new Color(183, 193, 185), new Color(224, 229, 232));
//        gbc.gridx = 1;
//        gbc.weightx = 0.5;
//        gbc.fill = GridBagConstraints.HORIZONTAL;
        buttonPanel.add(exitButton);

        gbc.gridx = 0;
        gbc.gridy++;
        gbc.gridwidth = 2; // 跨两列
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        mainPanel.add(buttonPanel, gbc);

        add(mainPanel);

        //事件
        //可以用lambda表达式，可以用内部匿名类，还可以先用类实现对应函数式接口然后直接new)
        //loginButton采用类实现ActionListener接口的方式，这样更加清晰
        loginButton.addActionListener(new LoginAction(this,usernameField, passwordField, logService));
        exitButton.addActionListener(e -> {System.exit(0);});
    }
}
