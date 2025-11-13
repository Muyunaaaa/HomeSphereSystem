package UI.Graphic.Dialog;

import model.Device;
import model.DeviceAction;
import model.HomeSphereSystem;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

public class AddActionDialog {

    /**
     * 显示添加动作对话框，并返回用户输入的 DeviceAction。
     * 若用户取消或输入无效，则返回 null。
     */
    public static DeviceAction showAddActionDialog(Component parent) {
        List<Device> devices = HomeSphereSystem.getInstance().getHousehold().getDevices();
        if (devices.isEmpty()) {
            JOptionPane.showMessageDialog(parent, "当前没有可用设备！", "提示", JOptionPane.WARNING_MESSAGE);
            return null;
        }

        // -------- 设备下拉框 --------
        Map<String, Device> deviceMap = new HashMap<>();
        String[] deviceNames = new String[devices.size()];
        for (int i = 0; i < devices.size(); i++) {
            Device d = devices.get(i);
            String display = d.getDeviceId() + " - " + d.getDeviceName();
            deviceNames[i] = display;
            deviceMap.put(display, d);
        }
        JComboBox<String> deviceComboBox = new JComboBox<>(deviceNames);

        // -------- 命令下拉框 --------
        JComboBox<String> commandComboBox = new JComboBox<>();
        updateCommands(deviceMap.get(deviceNames[0]), commandComboBox); // 初始化命令

        // 当选择不同设备时，动态刷新命令列表
        deviceComboBox.addActionListener(e -> {
            String selected = (String) deviceComboBox.getSelectedItem();
            if (selected != null) {
                Device device = deviceMap.get(selected);
                updateCommands(device, commandComboBox);
            }
        });

        // -------- 参数文本框 --------
        JTextField paramField = new JTextField();

        // -------- 面板 --------
        JPanel panel = new JPanel(new GridLayout(0, 2));
        panel.add(new JLabel("选择设备:")); panel.add(deviceComboBox);
        panel.add(new JLabel("命令:")); panel.add(commandComboBox);
        panel.add(new JLabel("参数:")); panel.add(paramField);

        int res = JOptionPane.showConfirmDialog(parent, panel, "添加设备动作",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (res == JOptionPane.OK_OPTION) {
            String selectedDevice = (String) deviceComboBox.getSelectedItem();
            String command = (String) commandComboBox.getSelectedItem();
            String param = paramField.getText().trim();

            if (selectedDevice == null || command == null) {
                JOptionPane.showMessageDialog(parent, "请选择设备和命令！", "错误", JOptionPane.ERROR_MESSAGE);
                return null;
            }

            try {
                return new DeviceAction(command, param, deviceMap.get(selectedDevice));
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(parent, "创建动作失败：" + ex.getMessage(), "错误", JOptionPane.ERROR_MESSAGE);
                return null;
            }
        }

        return null;
    }

    /**
     * 根据设备类型更新命令下拉框内容
     */
    private static void updateCommands(Device device, JComboBox<String> commandComboBox) {
        commandComboBox.removeAllItems();
        List<String> commands = new ArrayList<>();

        String type = device.getClass().getSimpleName();
        switch (type) {
            case "AirConditioner" -> {
                commands.add("powerOn");
                commands.add("powerOff");
                commands.add("setTemperature");
            }
            case "LightBulb" -> {
                commands.add("powerOn");
                commands.add("powerOff");
                commands.add("setBrightness");
                commands.add("setColorTemp");
            }
            case "SmartLock" -> {
                commands.add("lock");
                commands.add("unlock");
            }
            case "BathroomScale" -> {
                commands.add("measure");
                commands.add("updateFirmware");
            }
            default -> commands.add("powerOn");
        }

        for (String cmd : commands) {
            commandComboBox.addItem(cmd);
        }
    }
}
