package UI.Graphic.Dialog;

import UI.Graphic.Panel.DevicePanel;
import UI.Graphic.Panel.MemberPanel;
import model.Device;
import model.HomeSphereSystem;
import model.User;
import service.DeviceManagerService;
import service.MemberManageService;

import javax.swing.*;

public class RemoveDeviceDialog {
    public static void showRemoveDeviceDialog(DevicePanel parernt, DeviceManagerService deviceManagerService) {
        String id = JOptionPane.showInputDialog(parernt, "请输入要删除的设备ID：");
        if(id.matches("\\D+")){
            JOptionPane.showMessageDialog(parernt, "设备ID应为数字！", "错误", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (id == null || id.trim().isEmpty()) return;

        Device deviceToRemove = HomeSphereSystem.getInstance().getHousehold().findDeviceById(Integer.parseInt(id));
        if (deviceToRemove == null) {
            JOptionPane.showMessageDialog(parernt, "未找到该设备！", "错误", JOptionPane.ERROR_MESSAGE);
            return;
        }
        boolean removed = deviceManagerService.removeDeviceById(HomeSphereSystem.getInstance(),Integer.parseInt(id));
        if (removed) {
            parernt.refreshTable();
            JOptionPane.showMessageDialog(parernt, "设备删除成功！", "成功", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(parernt, "未找到该设备！", "错误", JOptionPane.ERROR_MESSAGE);
        }
    }
}
