package UI.Graphic.Panel;

import UI.Graphic.Dialog.AddDeviceDialog;
import UI.Graphic.Dialog.AddMemberDialog;
import UI.Graphic.Dialog.RemoveDeviceDialog;
import UI.Graphic.Dialog.RemoveMemberDialog;
import model.Device;
import model.HomeSphereSystem;
import model.User;
import service.DeviceManagerService;
import service.MemberManageService;
import util.UI.UIUtils;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Date;
import java.util.List;

public class DevicePanel extends JPanel {
    private JTable table;
    private DefaultTableModel tableModel;
    private JButton addButton, deleteButton;
    private DeviceManagerService deviceManagerService;

    public DevicePanel() {
        deviceManagerService = new DeviceManagerService();

        setLayout(new BorderLayout(10, 10));

        JLabel titleLabel = new JLabel("设备管理");
        titleLabel.setFont(new Font("Microsoft YaHei", Font.BOLD, 18));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        add(titleLabel, BorderLayout.NORTH);

        // 创建表格，设置其为滑动面板
        String[] columns = {"设备ID", "设备名"};
        tableModel = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int row, int column) { return false; }
        };
        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        // 初始化表格数据
        refreshTable();

        // 按钮面板
        JPanel buttonPanel = new JPanel();
        addButton = UIUtils.createBoardlessButton("添加设备",Color.GRAY);
        UIUtils.addHoverEffect(addButton, Color.GRAY, Color.LIGHT_GRAY);
        deleteButton = UIUtils.createBoardlessButton("删除设备",Color.GRAY);
        UIUtils.addHoverEffect(deleteButton, Color.GRAY, Color.LIGHT_GRAY);
        buttonPanel.add(addButton);
        buttonPanel.add(deleteButton);
        add(buttonPanel, BorderLayout.SOUTH);

        // 添加按钮监听器
        addButton.addActionListener(e -> AddDeviceDialog.showAddDeviceDialog(this, deviceManagerService));
        deleteButton.addActionListener(e -> RemoveDeviceDialog.showRemoveDeviceDialog(this, deviceManagerService));

        // 双击查看详情
        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    int row = table.getSelectedRow();
                    if (row != -1) {
                        Device d = HomeSphereSystem.getInstance().getHousehold().getDevices().get(row);
                        showDeviceDetail(d);
                    }
                }
            }
        });
    }

    public void refreshTable() {
        tableModel.setRowCount(0); // 清空
        for (Device d : HomeSphereSystem.getInstance().getHousehold().getDevices()) {
            tableModel.addRow(new Object[]{d.getDeviceId(), d.getDeviceName()});
        }
    }

    private void showDeviceDetail(Device d) {
        JOptionPane.showMessageDialog(this,
                "设备类型: " + d.getClass().getSimpleName() + "\nID: " + d.getDeviceId() + "\n设备名: " + d.getDeviceName() +
                        "\n是否在线: " + (d.isOnline()?"是":"否") + "\n厂商: " + d.getManufacturer().getName(),
                "设备详情",
                JOptionPane.INFORMATION_MESSAGE);
    }
}
