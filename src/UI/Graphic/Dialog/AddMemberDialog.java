package UI.Graphic.Dialog;

import UI.Graphic.Panel.MemberPanel;
import model.HomeSphereSystem;
import model.User;
import service.MemberManageService;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class AddMemberDialog {
    public static void showAddMemberDialog(MemberPanel parernt, MemberManageService memberManageService) {
        List<User> allMembers = HomeSphereSystem.getInstance().getHousehold().getUsers();

        JTextField idField = new JTextField();
        JTextField nameField = new JTextField();
        JTextField passwordField = new JTextField();
        JTextField emailField = new JTextField();
        JTextField isAdminField = new JTextField();

        JPanel panel = new JPanel(new GridLayout(0, 2));
        panel.add(new JLabel("ID:")); panel.add(idField);
        panel.add(new JLabel("用户名:")); panel.add(nameField);
        panel.add(new JLabel("密码:")); panel.add(passwordField);
        panel.add(new JLabel("邮箱:")); panel.add(emailField);
        panel.add(new JLabel("是否是管理员(是/否):")); panel.add(isAdminField);

        int result = JOptionPane.showConfirmDialog(parernt, panel, "添加成员",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (result == JOptionPane.OK_OPTION) {
            String id = idField.getText().trim();
            String name = nameField.getText().trim();
            String password = passwordField.getText().trim();
            String email = emailField.getText().trim();
            String isAdmin = (isAdminField.getText().trim().equals("是")) ? "true" : "false";

            if (id.isEmpty() || name.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(parernt, "ID、用户名和密码不能为空！", "错误", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // 检查是否已存在
            for (User u : allMembers) {
                if (u.getUserId() == Integer.parseInt(id)) {
                    JOptionPane.showMessageDialog(parernt, "该ID已存在！", "错误", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }

            User u = new User(Integer.parseInt(id), name, password, email, Boolean.parseBoolean(isAdmin));
            memberManageService.addMember(HomeSphereSystem.getInstance(),u);
            parernt.refreshTable();
            JOptionPane.showMessageDialog(parernt, "成员添加成功！", "成功", JOptionPane.INFORMATION_MESSAGE);
        }
    }
}
