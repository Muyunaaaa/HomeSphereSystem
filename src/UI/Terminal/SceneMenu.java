package UI.Terminal;

import exception.InvalidMenuOptionException;
import model.*;
import service.SceneManagerService;

public class SceneMenu extends Menu {
    SceneManagerService sceneManagerService = new SceneManagerService();
    @Override
    public void display() {
        StringBuilder sb  = new StringBuilder();
        sb.append("=== 场景管理 ===\n");
        sb.append("1. 创建新场景\n");
        sb.append("2. 触发场景\n");
        sb.append("3. 列出所有场景\n");
        sb.append("4. 返回上级\n");
        sb.append("请选择操作：");
        System.out.print(sb);
    }

    @Override
    public void select(HomeSphereSystem homeSphereSystem, String option) throws Exception{
        try {
            switch (option) {
                case "1" -> {
                    System.out.println(" ");
                    System.out.print("输入场景名称: ");
                    String sceneName = scanner.nextLine();
                    System.out.print("输入场景描述: ");
                    String sceneDescription = scanner.nextLine();
                    AutomationScene scene = sceneManagerService.createScene(homeSphereSystem, sceneName, sceneDescription);
                    while (true) {
                        System.out.println("当前场景中的设备操作: ");
                        for (DeviceAction da : scene.getActions()) {
                            System.out.println(da.getDevice().getDeviceName() + " - " + da.getCommand());
                        }
                        System.out.print("添加设备操作？(y/n): ");
                        String choice = scanner.nextLine();
                        if (choice.equalsIgnoreCase("n")) {
                            if(scene.getActions().isEmpty()){
                                break;
                            }
                            homeSphereSystem.getHousehold().addAutoScene(scene);
                            System.out.println("");
                            break;
                        } else if (choice.equalsIgnoreCase("y")) {
                            System.out.print("输入设备ID: ");
                            String str = scanner.nextLine();
                            boolean isNumeric = str.matches("\\d+");//以防不是纯数字报错
                            if (!isNumeric) {
                                System.out.println("请勿输入非数字id，请重试。");
                                continue;
                            }
                            int deviceId = Integer.parseInt(str);
                            Device device = homeSphereSystem.getHousehold().findDeviceById(deviceId);
                            if (device == null) {
                                System.out.println("未找到对应ID的设备，请确保该设备已经被添加到系统中。");
                                continue;
                            }
                            System.out.print("输入设备操作指令（例如powerOn/setTemperature): ");
                            String command = scanner.nextLine();
                            if (command.equalsIgnoreCase("powerOn")) {
                                sceneManagerService.addDeviceActionToScene(scene, device, command, "");
                            } else if (command.equalsIgnoreCase("setTemperature")) {
                                System.out.print("输入温度值: ");
                                String value = scanner.nextLine();
                                sceneManagerService.addDeviceActionToScene(scene, device, command, value);
                            } else {
                                System.out.println("不支持的指令类型，请重试。");
                                continue;
                            }
                        } else {
                            System.out.println("无效选择，请输入'y'或'n'");
                            System.out.println("");
                        }
                    }
                    nextMenu = this;
                }
                case "2" -> {
                    System.out.println(" ");
                    System.out.print("输入要触发的场景ID: ");
                    int sceneId = Integer.parseInt(scanner.nextLine());
                    AutomationScene sceneToTrigger = homeSphereSystem.getHousehold().findAutoSceneById(sceneId);
                    if (sceneToTrigger == null) {
                        System.out.println("场景ID无效，请重新输入。");
                    } else {
                        sceneManagerService.triggerScene(sceneToTrigger);
                        System.out.println("Manuallt triggering scene: " + sceneToTrigger.getName());
                        for (DeviceAction da : sceneToTrigger.getActions()) {
                            System.out.println(da.getDevice().getDeviceName() + " - " + da.getCommand());
                        }
                        System.out.print("场景已触发！");
                        System.out.println("");
                    }
                    nextMenu = this;
                }
                case "3" -> {
                    System.out.println(" ");
                    sceneManagerService.listScenes(homeSphereSystem);
                    nextMenu = this;
                }
                case "4" -> {
                    nextMenu = new MainMenu();
                }
                default -> {
                    System.out.println(" ");
                    System.out.println("无效选择，请重新输入。");
                    System.out.println("");
                    nextMenu = this;
                    throw new InvalidMenuOptionException("无效菜单选项");
                }
            }
        } catch (Exception e) {
            throw e;
        }
    }
}
