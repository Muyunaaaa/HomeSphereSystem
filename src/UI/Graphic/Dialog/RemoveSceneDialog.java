package UI.Graphic.Dialog;

import UI.Graphic.Panel.ScenePanel;
import model.AutomationScene;
import model.HomeSphereSystem;
import service.SceneManagerService;

import javax.swing.*;

public class RemoveSceneDialog {
    public static void showRemoveSceneDialog(ScenePanel parent, SceneManagerService sceneManagerService) {
        String id = JOptionPane.showInputDialog(parent, "请输入要删除的场景ID：");
        if (id == null || id.trim().isEmpty()) return; // 用户取消或输入空
        if (id.matches("\\D+")) {
            JOptionPane.showMessageDialog(parent, "场景ID应为数字！", "错误", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int sceneId = Integer.parseInt(id);
        AutomationScene sceneToRemove = HomeSphereSystem.getInstance().getHousehold().findAutoSceneById(sceneId);

        if (sceneToRemove == null) {
            JOptionPane.showMessageDialog(parent, "未找到该场景！", "错误", JOptionPane.ERROR_MESSAGE);
            return;
        }

        boolean removed = sceneManagerService.removeSceneById(HomeSphereSystem.getInstance(), sceneId);
        if (removed) {
            parent.refreshTable();
            JOptionPane.showMessageDialog(parent, "场景删除成功！", "成功", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(parent, "删除失败，未找到该场景！", "错误", JOptionPane.ERROR_MESSAGE);
        }
    }
}
