package service;

import exception.InvalidBrightnessException;
import exception.InvalidColorTemperatureException;
import exception.InvalidMenuOptionException;
import exception.InvalidTemperatureException;
import model.*;

public class SceneManagerService {
    public SceneManagerService() {}

    public void addDeviceActionToScene(AutomationScene scene, Device device, String command, String parameters) throws Exception {
        if (scene == null || device == null || command == null) {
            throw new IllegalArgumentException("scene or device or command is null");
        }
        try {
            if (device instanceof AirConditioner) {
                switch (command.toLowerCase()) {
                    case "settemperature":
                        if (parameters.matches("\\d+")) {
                            double finalTemp = Double.parseDouble(parameters);
                            if (finalTemp < 19 || finalTemp > 32) {
                                throw new InvalidTemperatureException("空调温度必须在19到32度之间");
                            }
                            DeviceAction action = new DeviceAction(command, parameters, device);
                            scene.addAction(action);
                        } else if (parameters.equals("--help")) {
                            System.out.println("参数必须是整数，表示目标温度（19-32度之间）。");
                        } else {
                            throw new InvalidMenuOptionException("无效参数，请输入--help获取帮助。");
                        }
                        break;

                    case "poweron":
                        DeviceAction powerOnAction = new DeviceAction(command, parameters, device);
                        scene.addAction(powerOnAction);
                        break;

                    case "poweroff":
                        DeviceAction powerOffAction = new DeviceAction(command, parameters, device);
                        scene.addAction(powerOffAction);
                        break;

                    case "--help":
                        //...
                    default:
                        throw new InvalidMenuOptionException("无效菜单选项，请输入--help获取帮助。");
                }
            }
            if (device instanceof BathroomScale) {
                switch (command.toLowerCase()) {
                    case "--help":
                        StringBuilder helpMessage = new StringBuilder();
                        helpMessage.append("智能体重秤暂无命令\n");
                        System.out.println(helpMessage);
                        break;
                    default:
                        throw new InvalidMenuOptionException("无效命令，请输入--help获取帮助。");
                }
            }
            if (device instanceof SmartLock) {
                switch (command.toLowerCase()) {
                    case "unlock":
                        DeviceAction unLockAction = new DeviceAction(command, parameters, device);
                        scene.addAction(unLockAction);
                        break;

                    case "lock":
                        DeviceAction LockAction = new DeviceAction(command, parameters, device);
                        scene.addAction(LockAction);
                        break;

                    case "--help":
                        StringBuilder helpMessage = new StringBuilder();
                        helpMessage.append("可用命令:\n");
                        helpMessage.append("unlock - 解锁门锁\n");
                        helpMessage.append("lock - 锁定门锁\n");
                        System.out.println(helpMessage.toString());
                        break;
                    default:
                        throw new InvalidMenuOptionException("无效命令，请输入--help获取帮助。");
                }
            }
            if (device instanceof LightBulb) {
                switch (command.toLowerCase()) {
                    case "setbrightness":
                        if (parameters.matches("\\d+")) {
                            int value = Integer.parseInt(parameters);
                            int finalBrightness = value;
                            if (finalBrightness < 0 || finalBrightness > 100) {
                                throw new InvalidBrightnessException("灯泡亮度必须在0到100之间");
                            }
                            DeviceAction setBrightnessAction = new DeviceAction(command, parameters, device);
                            scene.addAction(setBrightnessAction);
                        } else if (parameters.equals("--help")) {
                            System.out.println("参数必须是整数，应在0-100之间，表示亮度值。");
                        } else {
                            throw new InvalidMenuOptionException("无效参数，请输入--help获取帮助。");
                        }
                        break;

                    case "setcolortemperature":
                        if (parameters.matches("\\d+")) {
                            int value = Integer.parseInt(parameters);
                            int finalTemp = value;
                            if (finalTemp < 2300 || finalTemp > 7000) {
                                throw new InvalidColorTemperatureException("灯泡色温必须在2300到7000之间");
                            }
                            DeviceAction setColorTemperatureAction = new DeviceAction(command, parameters, device);
                            scene.addAction(setColorTemperatureAction);
                        }else if (parameters.equals("--help")) {
                            System.out.println("参数必须是整数，应在2300-7000之间，表示色温。");
                        } else {
                            throw new InvalidMenuOptionException("无效参数，请输入--help获取帮助。");
                        }
                        break;

                    case "poweron":
                        DeviceAction powerOnAction = new DeviceAction(command, parameters, device);
                        scene.addAction(powerOnAction);
                        break;

                    case "poweroff":
                        DeviceAction powerOffAction = new DeviceAction(command, parameters, device);
                        scene.addAction(powerOffAction);
                        break;

                    case "--help":
                        StringBuilder helpMessage = new StringBuilder();
                        helpMessage.append("可用命令:\n");
                        helpMessage.append("setBrightness <0-100> - 设置灯泡亮度\n");
                        helpMessage.append("setColorTemp <2300-7000> - 设置灯泡色温\n");
                        helpMessage.append("powerOn - 打开灯泡电源\n");
                        helpMessage.append("powerOff - 关闭灯泡电源\n");
                        System.out.println(helpMessage.toString());
                        break;
                    default:
                        throw new InvalidMenuOptionException("无效菜单选项，请输入--help获取帮助。");
                }
            }
        } catch (Exception e) {
            throw e;
        }
    }

    public AutomationScene createScene(HomeSphereSystem homeSphereSystem, String name, String description) {
        int sceneId = 1;
        for (AutomationScene scene : homeSphereSystem.getHousehold().getAutoScenes()) {
            if (scene.getSceneld() >= sceneId) {
                sceneId = scene.getSceneld() + 1;
            }
        }
        AutomationScene scene = new AutomationScene(sceneId, name, description);
        return scene;
    }

    public boolean triggerScene(AutomationScene scene) throws Exception {
        try {
            if (scene == null) {
                throw new IllegalArgumentException("scene is null");
            }
            for (DeviceAction action : scene.getActions()) {
                action.execute();
            }
            return true;
        } catch (Exception e) {
            throw e;
        }
    }

    public boolean listScenes(HomeSphereSystem homeSphereSystem) {
        return homeSphereSystem.displayAutoScenes();
    }

    public boolean removeSceneById(HomeSphereSystem homeSphereSystem, int id) {
        AutomationScene scene = homeSphereSystem.getHousehold().findAutoSceneById(id);
        if (homeSphereSystem == null || scene == null) {
            throw new IllegalArgumentException("homeSphereSystem or scene is null");
        }
        homeSphereSystem.getHousehold().getAutoScenes().remove(scene);
        return true;
    }
}
