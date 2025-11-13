package UI.Graphic.Dialog;

import UI.Graphic.Panel.MemberPanel;
import model.HomeSphereSystem;
import model.User;
import service.MemberManageService;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class RemoveMemberDialog {
    public static void showRemoveMemberDialog(MemberPanel parernt, MemberManageService memberManageService) {
        String id = JOptionPane.showInputDialog(parernt, "请输入要删除的成员ID：");
        if (id == null || id.trim().isEmpty()) return;
        if(id.matches("\\D+")){
            JOptionPane.showMessageDialog(parernt, "成员ID应为数字！", "错误", JOptionPane.ERROR_MESSAGE);
            return;
        }

        User userToRemove = HomeSphereSystem.getInstance().getHousehold().findUserById(Integer.parseInt(id));
        if (userToRemove == null) {
            JOptionPane.showMessageDialog(parernt, "未找到该成员！", "错误", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (userToRemove.equals(HomeSphereSystem.getInstance().getHousehold().getAdmin())) {
            JOptionPane.showMessageDialog(parernt, "无法删除管理员！", "错误", JOptionPane.ERROR_MESSAGE);
            return;
        }
        boolean removed = memberManageService.removeMember(HomeSphereSystem.getInstance(),userToRemove);
        if (removed) {
            parernt.refreshTable();
            JOptionPane.showMessageDialog(parernt, "成员删除成功！", "成功", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(parernt, "未找到该成员！", "错误", JOptionPane.ERROR_MESSAGE);
        }
    }
}
