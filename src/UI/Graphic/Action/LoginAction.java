package UI.Graphic.Action;

import model.HomeSphereSystem;
import service.LogService;
import UI.Graphic.Frame.MainFrame;
import util.UI.UIUtils;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginAction implements ActionListener {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JFrame parent;
    private LogService logService;

    public LoginAction(JFrame parent, JTextField usernameField, JPasswordField passwordField, LogService logService) {
        this.parent = parent;
        this.usernameField = usernameField;
        this.passwordField = passwordField;
        this.logService = logService;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            String username = usernameField.getText().trim();
            String password = new String(passwordField.getPassword());

            // 预设管理员账号
            if (username.equals("admin") && password.equals("admin")) {
                UIUtils.showInfo(parent, "登录成功，欢迎！");
                parent.dispose();
                // 打开主界面
                SwingUtilities.invokeLater(() -> new MainFrame());
                return;
            }

            if (username.isEmpty() || password.isEmpty()) {
                UIUtils.showInfo(parent, "用户名或密码不能为空");
                return;
            }

            // 调用 LogService 登录验证
            Boolean isLogged = logService.log(HomeSphereSystem.getInstance(), username, password);
            if (isLogged) {
                UIUtils.showInfo(parent, "登录成功，欢迎！");
                parent.dispose();
                // 登录成功后打开主界面
                SwingUtilities.invokeLater(() -> new MainFrame());
            } else {
                UIUtils.showError(parent, "登录失败，用户名或密码错误");
            }
        } catch (Exception ex) {
            UIUtils.showError(parent, "登录失败: " + ex.getMessage());
        }
    }
}
