package UI.Graphic.Panel;

import UI.Graphic.Dialog.AddSceneDialog;
import UI.Graphic.Dialog.RemoveSceneDialog;
import model.AutomationScene;
import model.HomeSphereSystem;
import service.SceneManagerService;
import util.UI.UIUtils;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

public class ScenePanel extends JPanel {
    private JTable table;
    private DefaultTableModel tableModel;
    private JButton addButton, deleteButton, executeButton;
    private JComboBox<String> sceneComboBox; // 下拉框
    private SceneManagerService sceneManagerService;

    public ScenePanel() {
        sceneManagerService = new SceneManagerService();

        setLayout(new BorderLayout(10, 10));

        JLabel titleLabel = new JLabel("场景管理");
        titleLabel.setFont(new Font("Microsoft YaHei", Font.BOLD, 18));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        add(titleLabel, BorderLayout.NORTH);

        // 下拉框初始化
        sceneComboBox = new JComboBox<>();

        // 创建表格
        String[] columns = {"场景ID", "场景名称", "描述"};
        tableModel = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int row, int column) { return false; }
        };
        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        // 按钮面板（添加、删除、触发 + 下拉框）
        JPanel buttonPanel = new JPanel();
        addButton = UIUtils.createBoardlessButton("添加场景", Color.GRAY);
        UIUtils.addHoverEffect(addButton,  Color.GRAY, Color.LIGHT_GRAY);
        deleteButton = UIUtils.createBoardlessButton("删除场景", Color.GRAY);
        UIUtils.addHoverEffect(deleteButton,  Color.GRAY, Color.LIGHT_GRAY);
        executeButton = UIUtils.createBoardlessButton("触发场景", Color.GRAY);
        UIUtils.addHoverEffect(executeButton,  Color.GRAY, Color.LIGHT_GRAY);

        buttonPanel.add(addButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(sceneComboBox);
        buttonPanel.add(executeButton);

        add(buttonPanel, BorderLayout.SOUTH);

        // 初始化表格和下拉框内容
        refreshTable();

        // 按钮事件
        addButton.addActionListener(e ->
                AddSceneDialog.showAddSceneDialog(this, sceneManagerService)
        );

        deleteButton.addActionListener(e -> {
            RemoveSceneDialog.showRemoveSceneDialog(this, sceneManagerService);
            refreshTable();
        });

        executeButton.addActionListener(e -> {
            String selected = (String) sceneComboBox.getSelectedItem();
            if (selected == null) {
                JOptionPane.showMessageDialog(this, "请先选择一个场景！", "提示", JOptionPane.WARNING_MESSAGE);
                return;
            }
            // 选中格式是 id_name
            int id = Integer.parseInt(selected.split("_")[0]);
            AutomationScene scene = HomeSphereSystem.getInstance().getHousehold().findAutoSceneById(id);
            if (scene != null) {
                try {
                    sceneManagerService.triggerScene(scene);
                    JOptionPane.showMessageDialog(this, "场景 '" + scene.getName() + "' 已执行完成！",
                            "提示", JOptionPane.INFORMATION_MESSAGE);
                } catch (Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(this, "执行失败：" + ex.getMessage(), "错误", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // 双击查看详情
        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    int row = table.getSelectedRow();
                    if (row != -1) {
                        AutomationScene scene = HomeSphereSystem.getInstance().getHousehold().getAutoScenes().get(row);
                        showSceneDetail(scene);
                    }
                }
            }
        });
    }

    public void refreshTable() {
        // 刷新表格
        tableModel.setRowCount(0);
        for (AutomationScene s : HomeSphereSystem.getInstance().getHousehold().getAutoScenes()) {
            tableModel.addRow(new Object[]{s.getSceneld(), s.getName(), s.getDescription()});
        }
        // 刷新下拉框
        refreshSceneComboBox();
    }

    private void refreshSceneComboBox() {
        if (sceneComboBox == null) return; // 防止空指针
        sceneComboBox.removeAllItems();
        List<AutomationScene> scenes = HomeSphereSystem.getInstance().getHousehold().getAutoScenes();
        for (AutomationScene s : scenes) {
            sceneComboBox.addItem(s.getSceneld() + "_" + s.getName());
        }
    }

    private void showSceneDetail(AutomationScene s) {
        StringBuilder actionsText = new StringBuilder();
        if (s.getActions() == null || s.getActions().isEmpty()) {
            actionsText.append("无");
        } else {
            for (int i = 0; i < s.getActions().size(); i++) {
                actionsText.append(i + 1).append(". ")
                        .append(s.getActions().get(i).toString())
                        .append("\n");
            }
        }

        JOptionPane.showMessageDialog(this,
                "场景ID: " + s.getSceneld() +
                        "\n场景名称: " + s.getName() +
                        "\n描述: " + s.getDescription() +
                        "\n设备动作:\n" + actionsText,
                "场景详情",
                JOptionPane.INFORMATION_MESSAGE);
    }
}
