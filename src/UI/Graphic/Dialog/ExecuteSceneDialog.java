package UI.Graphic.Dialog;

import model.AutomationScene;
import model.HomeSphereSystem;
import service.SceneManagerService;

import javax.swing.*;
import java.awt.*;

public class ExecuteSceneDialog {

    public static void showExecuteSceneDialog(Component parent, SceneManagerService service) {
        String idStr = JOptionPane.showInputDialog(parent, "请输入要执行的场景ID：");
        if (idStr == null || idStr.trim().isEmpty()) return;

        if (!idStr.matches("\\d+")) {
            JOptionPane.showMessageDialog(parent, "场景ID应为数字！", "错误", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int sceneId = Integer.parseInt(idStr.trim());
        AutomationScene scene = HomeSphereSystem.getInstance().getHousehold().findAutoSceneById(sceneId);

        if (scene == null) {
            JOptionPane.showMessageDialog(parent, "未找到该场景！", "错误", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            service.triggerScene(scene);

            // 构建提示信息，只显示设备行为ID和名称
            StringBuilder sb = new StringBuilder();
            scene.getActions().forEach(action -> {
                String actionCommand = action != null ? action.getCommand() : "未知指令";
                String actionParam = action != null ? action.getParameters(): "无参数";
                String deviceId = action != null && action.getDevice() != null ? String.valueOf(action.getDevice().getDeviceId()) : "未知设备";
                sb.append("指令: ").append(actionCommand)
                        .append(", 参数: ").append(actionParam)
                        .append(", 被操作设备ID:").append(deviceId).append("\n");
            });

            JOptionPane.showMessageDialog(parent,
                    "场景 '" + scene.getName() + "' 已执行完成！\n动作详情:\n" + sb.toString(),
                    "提示", JOptionPane.INFORMATION_MESSAGE);

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(parent, "执行场景失败: " + e.getMessage(),
                    "错误", JOptionPane.ERROR_MESSAGE);
        }
    }
}
