package UI.Graphic.Dialog;

import UI.Graphic.Panel.DevicePanel;
import model.*;
import service.DeviceManagerService;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AddDeviceDialog {

    public static void showAddDeviceDialog(DevicePanel parent,
                                           DeviceManagerService deviceManageService) {

        // 所有厂商和房间信息
        List<Manufacturer> allManufacturers = HomeSphereSystem.getInstance().getManufacturers();
        List<Room> allRooms = HomeSphereSystem.getInstance().getHousehold().getRooms();

        // --------- 设备类型选择下拉框 ----------
        String[] deviceTypes = {"AirConditioner", "SmartLock", "LightBulb", "BathroomScale"};
        JComboBox<String> typeComboBox = new JComboBox<>(deviceTypes);

        // --------- 厂商选择下拉框 ----------
        JComboBox<Manufacturer> manufacturerComboBox = new JComboBox<>();
        for (Manufacturer m : allManufacturers) {
            manufacturerComboBox.addItem(m);
        }

        // --------- 房间选择下拉框 ----------
        JComboBox<Room> roomComboBox = new JComboBox<>();
        for (Room r : allRooms) {
            roomComboBox.addItem(r);
        }

        // --------- 动态表单面板 ----------
        JPanel dynamicPanel = new JPanel(new GridLayout(0, 2));

        // --------- 顶层面板 ----------
        JPanel panel = new JPanel(new BorderLayout());
        JPanel topPanel = new JPanel(new GridLayout(0, 2));
        topPanel.add(new JLabel("设备类型:"));
        topPanel.add(typeComboBox);
        topPanel.add(new JLabel("厂商:"));
        topPanel.add(manufacturerComboBox);
        topPanel.add(new JLabel("所属房间:"));
        topPanel.add(roomComboBox);

        panel.add(topPanel, BorderLayout.NORTH);
        panel.add(dynamicPanel, BorderLayout.CENTER);

        // 用 Map 存储当前生成的输入组件
        Map<String, JComponent> fieldMap = new HashMap<>();

        // --------- 动态字段生成方法 ----------
        Runnable updateFields = () -> {
            dynamicPanel.removeAll();
            fieldMap.clear();

            // 通用字段
            JTextField idField = new JTextField();
            JTextField nameField = new JTextField();

            dynamicPanel.add(new JLabel("设备ID:"));
            dynamicPanel.add(idField);
            dynamicPanel.add(new JLabel("设备名称:"));
            dynamicPanel.add(nameField);

            fieldMap.put("id", idField);
            fieldMap.put("name", nameField);

            // 根据设备类型添加特定字段
            String selectedType = (String) typeComboBox.getSelectedItem();

            switch (selectedType) {
                case "AirConditioner" -> {
                    JTextField targetTempField = new JTextField();
                    dynamicPanel.add(new JLabel("目标温度:"));
                    dynamicPanel.add(targetTempField);
                    fieldMap.put("targetTemp", targetTempField);
                }
                case "BathroomScale" -> {
                }
                case "SmartLock" -> {
                    JCheckBox lockedBox = new JCheckBox("已锁定");
                    JTextField batteryField = new JTextField();
                    dynamicPanel.add(new JLabel("锁定状态:"));
                    dynamicPanel.add(lockedBox);
                    fieldMap.put("locked", lockedBox);
                }
                case "LightBulb" -> {
                    JTextField brightnessField = new JTextField();
                    JTextField colorTempField = new JTextField();
                    dynamicPanel.add(new JLabel("亮度(0-100):"));
                    dynamicPanel.add(brightnessField);
                    dynamicPanel.add(new JLabel("色温值:"));
                    dynamicPanel.add(colorTempField);
                    fieldMap.put("brightness", brightnessField);
                    fieldMap.put("colorTemp", colorTempField);
                }
            }

            dynamicPanel.revalidate();
            dynamicPanel.repaint();
        };

        // 初始生成
        updateFields.run();

        // 监听设备类型切换
        typeComboBox.addActionListener(e -> updateFields.run());

        // --------- 显示对话框 ----------
        int result = JOptionPane.showConfirmDialog(parent, panel, "添加设备",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (result == JOptionPane.OK_OPTION) {
            try {
                int deviceId = Integer.parseInt(((JTextField) fieldMap.get("id")).getText().trim());
                String deviceName = ((JTextField) fieldMap.get("name")).getText().trim();

                Manufacturer manufacturer = (Manufacturer) manufacturerComboBox.getSelectedItem();
                Room selectedRoom = (Room) roomComboBox.getSelectedItem();

                String selectedType = (String) typeComboBox.getSelectedItem();
                Device device = null;

                switch (selectedType) {
                    case "AirConditioner" -> {
                        double targetTemp = Double.parseDouble(((JTextField) fieldMap.get("targetTemp")).getText().trim());
                        AirConditioner ac = new AirConditioner();
                        ac.setTargetTemp(targetTemp);
                        device = ac;
                    }
                    case "BathroomScale" -> {
                        BathroomScale scale = new BathroomScale();
                        device = scale;
                    }
                    case "SmartLock" -> {
                        boolean locked = ((JCheckBox) fieldMap.get("locked")).isSelected();
                        SmartLock lock = new SmartLock();
                        lock.setLocked(locked);
                        device = lock;
                    }
                    case "LightBulb" -> {
                        int brightness = Integer.parseInt(((JTextField) fieldMap.get("brightness")).getText().trim());
                        int colorTemp = Integer.parseInt(((JTextField) fieldMap.get("colorTemp")).getText().trim());
                        LightBulb bulb = new LightBulb();
                        bulb.setBrightness(brightness);
                        bulb.setColorTemp(colorTemp);
                        device = bulb;
                    }
                }

                if (device != null) {
                    device.setDeviceId(deviceId);
                    device.setDeviceName(deviceName);
                    device.setManufacturer(manufacturer);


                    deviceManageService.addDevice(device,selectedRoom);
                    JOptionPane.showMessageDialog(parent, "设备添加成功！", "成功", JOptionPane.INFORMATION_MESSAGE);
                    parent.refreshTable();
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(parent, "输入格式错误：" + ex.getMessage(),
                        "错误", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
