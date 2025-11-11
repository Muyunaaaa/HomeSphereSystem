
package model;

import exception.InvalidBrightnessException;
import exception.InvalidColorTemperatureException;
import exception.InvalidMenuOptionException;
import exception.InvalidTemperatureException;

import java.util.Date;

/**
 * 设备动作类，表示对设备执行的具体动作
 * 包含命令、参数和目标设备信息
 *
 * @author 冯于洋
 * @version 1.0
 */
public class DeviceAction {
    /**
     * 执行命令
     */
    private String command;
    /**
     * 命令参数
     */
    private String parameters;
    /**
     * 目标设备
     */
    private Device device;

    public DeviceAction() {}
    /**
     * 构造函数
     *
     * @param command    执行命令
     * @param parameters 命令参数
     */
    public DeviceAction(String command, String parameters, Device device) {
        this.command = command;
        this.parameters = parameters;
        this.device = device;
    }

    /**
     * 获取执行命令
     *
     * @return 执行命令
     */
    public String getCommand() {
        return command;
    }

    /**
     * 获取命令参数
     *
     * @return 命令参数
     */
    public String getParameters() {
        return parameters;
    }

    /**
     * 获取目标设备
     *
     * @return 目标设备
     */
    public Device getDevice() {
        return device;
    }

    /**
     * 设置目标设备
     *
     * @param device 目标设备
     */
    public void setDevice(Device device) {
        this.device = device;
    }

    @Override
    public String toString() {
        return "DeviceAction{command='" + command + "', parameters='" + parameters + "', deviceId=" + device.getDeviceId() + "}";
    }

    /**
     * 执行设备动作
     * 根据设备类型和命令执行相应的操作
     */
    public void execute() {
        if (device == null) return;
        if (device instanceof AirConditioner) {
            switch (command.toLowerCase()) {
                case "settemperature":
                    double value = Double.parseDouble(parameters);
                    double finalTemp = value;
                    if (finalTemp < 19) finalTemp = 19;
                    if (finalTemp > 31) finalTemp = 31;
                    ((AirConditioner) device).setTargetTemp(finalTemp);
                    RunningLog log = new RunningLog(new Date(), "setTargetTemp:" + finalTemp, RunningLog.Type.INFO, "''");
                    device.addRunningLog(log);
                    break;

                case "poweron":
                    device.powerOn();
                    RunningLog powerOnlog = new RunningLog(new Date(), "powerOn", RunningLog.Type.INFO, "''");
                    device.addRunningLog(powerOnlog);
                    break;

                case "poweroff":
                    device.powerOff();
                    RunningLog log2 = new RunningLog(new Date(), "powerOff", RunningLog.Type.INFO, "''");
                    device.addRunningLog(log2);
                    break;
            }
        }
        if (device instanceof BathroomScale) {
        }
        if (device instanceof SmartLock) {
            switch (command.toLowerCase()) {
                case "unlock":
                    if (((SmartLock) device).isLocked()) {
                        ((SmartLock) device).toggleLocked();
                        RunningLog log = new RunningLog(new Date(), "unlock", RunningLog.Type.INFO, "''");
                        device.addRunningLog(log);
                    } else {
                        System.out.println("门锁已处于解锁状态，无需重复操作。");
                    }
                    break;

                case "lock":
                    if (!((SmartLock) device).isLocked()) {
                        ((SmartLock) device).toggleLocked();
                        RunningLog log2 = new RunningLog(new Date(), "lock", RunningLog.Type.INFO, "''");
                        device.addRunningLog(log2);
                    } else {
                        System.out.println("门锁已处于锁定状态，无需重复操作。");
                    }
                    break;
            }
        }
        if (device instanceof LightBulb) {
            switch (command.toLowerCase()) {
                case "setbrightness":
                    int value = Integer.parseInt(parameters);
                    int finalBrightness = value;
                    if (finalBrightness < 0) finalBrightness = 0;
                    if (finalBrightness > 100) finalBrightness = 100;
                    ((LightBulb) device).setBrightness(finalBrightness);
                    RunningLog log = new RunningLog(new Date(), "setBrightness:" + finalBrightness, RunningLog.Type.INFO, "''");
                    device.addRunningLog(log);
                    break;

                case "setcolortemperature":
                    int newvalue = Integer.parseInt(parameters);
                    int finalTemp = newvalue;
                    if (finalTemp < 2300) finalTemp = 2300;
                    if (finalTemp > 7000) finalTemp = 7000;
                    ((LightBulb) device).setColorTemp(finalTemp);
                    RunningLog log2 = new RunningLog(new Date(), "setColorTemp:" + finalTemp, RunningLog.Type.INFO, "''");
                    device.addRunningLog(log2);
                    break;

                case "poweron":
                    device.powerOn();
                    RunningLog log3 = new RunningLog(new Date(), "powerOn", RunningLog.Type.INFO, "''");
                    device.addRunningLog(log3);
                    break;

                case "poweroff":
                    device.powerOff();
                    RunningLog log4 = new RunningLog(new Date(), "powerOff", RunningLog.Type.INFO, "''");
                    device.addRunningLog(log4);
                    break;
            }
        }
    }
}
