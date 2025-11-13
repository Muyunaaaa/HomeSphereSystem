package UI.Graphic.Dialog;

import UI.Graphic.Panel.ScenePanel;
import model.AutomationScene;
import model.DeviceAction;
import model.HomeSphereSystem;
import service.SceneManagerService;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class AddSceneDialog {
    public static void showAddSceneDialog(ScenePanel parent, SceneManagerService sceneManagerService) {
        JTextField idField = new JTextField();
        JTextField nameField = new JTextField();
        JTextField descField = new JTextField();

        // 用于展示当前添加的DeviceAction
        DefaultListModel<String> actionListModel = new DefaultListModel<>();
        JList<String> actionList = new JList<>(actionListModel);
        actionList.setVisibleRowCount(5);
        JScrollPane actionScroll = new JScrollPane(actionList);

        List<DeviceAction> actions = new ArrayList<>();

        JButton addActionButton = new JButton("添加设备动作");
        addActionButton.addActionListener(e -> {
            DeviceAction action = AddActionDialog.showAddActionDialog(parent);
            if (action != null) {
                actions.add(action);
                actionListModel.addElement(
                        "DeviceAction{command='" + action.getCommand() +
                                "', parameters='" + action.getParameters() +
                                "', deviceId=" + action.getDevice().getDeviceId() + "}"
                );
            }
        });

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0; gbc.gridy = 0; panel.add(new JLabel("场景ID:"), gbc);
        gbc.gridx = 1; panel.add(idField, gbc);
        gbc.gridx = 0; gbc.gridy = 1; panel.add(new JLabel("场景名称:"), gbc);
        gbc.gridx = 1; panel.add(nameField, gbc);
        gbc.gridx = 0; gbc.gridy = 2; panel.add(new JLabel("场景描述:"), gbc);
        gbc.gridx = 1; panel.add(descField, gbc);

        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        panel.add(addActionButton, gbc);

        gbc.gridy = 4;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 1.0; gbc.weighty = 1.0;
        panel.add(actionScroll, gbc);

        int result = JOptionPane.showConfirmDialog(parent, panel, "添加自动化场景",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (result == JOptionPane.OK_OPTION) {
            String idText = idField.getText().trim();
            String name = nameField.getText().trim();
            String desc = descField.getText().trim();

            if (idText.isEmpty() || name.isEmpty()) {
                JOptionPane.showMessageDialog(parent, "场景ID和名称不能为空！", "错误", JOptionPane.ERROR_MESSAGE);
                return;
            }

            int sceneId;
            try {
                sceneId = Integer.parseInt(idText);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(parent, "场景ID必须为数字！", "错误", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // 检查是否重复
            if (HomeSphereSystem.getInstance().getHousehold().findAutoSceneById(sceneId) != null) {
                JOptionPane.showMessageDialog(parent, "该场景ID已存在！", "错误", JOptionPane.ERROR_MESSAGE);
                return;
            }

            AutomationScene newScene = new AutomationScene();
            newScene.setSceneId(sceneId);
            newScene.setName(name);
            newScene.setDescription(desc);
            newScene.setActions(actions);

            HomeSphereSystem.getInstance().getHousehold().addAutoScene(newScene);
            parent.refreshTable();

            JOptionPane.showMessageDialog(parent, "场景添加成功！", "成功", JOptionPane.INFORMATION_MESSAGE);
        }
    }
}
