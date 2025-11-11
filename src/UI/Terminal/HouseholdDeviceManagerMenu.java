package UI.Terminal;

import exception.InvalidMenuOptionException;
import factory.AirConditionerFactory;
import factory.BathroomScaleFactory;
import factory.LightBulbFactory;
import factory.SmartLockFactory;
import model.*;
import service.DeviceManagerService;

public class HouseholdDeviceManagerMenu extends Menu {
    private DeviceManagerService deviceManagerService = new DeviceManagerService();
    @Override
    public void display() {
        StringBuilder sb  = new StringBuilder();
        sb.append("=== 设备管理 ===\n");
        sb.append("1. 添加设备\n");
        sb.append("2. 移除设备\n");
        sb.append("3. 列出所有设备\n");
        sb.append("4. 返回上级\n");
        sb.append("请选择操作：");
        System.out.print(sb);
    }

    @Override
    public void select(HomeSphereSystem homeSphereSystem, String option) {
        switch (option){
            case "1" -> {
                System.out.println(" ");
                System.out.print("输入设备名称: ");
                String deviceName = scanner.nextLine();
                System.out.print("选择设备类型（1.空调 2.智能灯泡 3.智能锁 4.智能体重秤）: ");
                String param = scanner.nextLine();
                Device device = switch (param) {
                    case "1" -> {
                        Manufacturer airConditionerManufacturer =
                                new Manufacturer(1, "AirConditionerManufacturer", "ZIGBEE, WIFI");
                        yield airConditionerManufacturer.generateDevice(
                                new AirConditionerFactory(),
                                deviceName
                        );
                    }
                    case "2" -> {
                        Manufacturer lightBulbManufacturer =
                                new Manufacturer(2, "LightBulbManufacturer", "ZIGBEE, WIFI");
                        yield lightBulbManufacturer.generateDevice(
                                new LightBulbFactory(),
                                deviceName
                        );
                    }
                    case "3" -> {
                        Manufacturer smartLockManufacturer =
                                new Manufacturer(3, "SmartLockManufacturer", "ZIGBEE, WIFI");
                        yield smartLockManufacturer.generateDevice(
                                new SmartLockFactory(),
                                deviceName
                        );
                    }
                    case "4" -> {
                        Manufacturer bathroomScaleManufacturer =
                                new Manufacturer(4, "BathroomScaleManufacturer", "ZIGBEE, WIFI");
                        yield bathroomScaleManufacturer.generateDevice(
                                new BathroomScaleFactory(),
                                deviceName
                        );
                    }
                    default -> throw new InvalidMenuOptionException("无效设备类型选项");
                };
                System.out.print("输入要添加到的房间ID: ");
                String roomId = scanner.nextLine();
                Room room = homeSphereSystem.getHousehold().findRoomById(Integer.parseInt(roomId));
                boolean success = deviceManagerService.addDevice(device,room);
                if (success) {
                    System.out.println("设备添加成功！");
                    System.out.println("");
                    nextMenu = this;
                } else {
                    System.out.println("设备添加失败");
                    System.out.println("");
                    nextMenu = this;
                }
            }
            case "2" -> {
                System.out.println(" ");
                System.out.print("输入要移除的设备ID: ");
                String deviceID = scanner.nextLine();
                Device deviceToRemove = homeSphereSystem.getHousehold().findDeviceById(Integer.parseInt(deviceID));
                boolean success = false;
                for(Room r : homeSphereSystem.getHousehold().getRooms()){
                    if(r.getDevices().contains(deviceToRemove)){
                        success = deviceManagerService.removeDevice(deviceToRemove,r);
                        break;
                    }
                }
                if (success) {
                    System.out.println("设备移除成功！");
                    System.out.println("");
                    nextMenu = this;
                } else {
                    System.out.println("设备移除失败");
                    System.out.println("");
                    nextMenu = this;
                }
            }
            case "3" -> {
                System.out.println(" ");
                deviceManagerService.listAllDevices(homeSphereSystem);
                nextMenu = this;
            }
            case "4" -> {
                System.out.println(" ");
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
    }
}
