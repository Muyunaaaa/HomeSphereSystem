package test;

import UI.Terminal.LogMenu;
import model.*;
import service.LogService;
import service.SceneManagerService;

import java.util.List;
import java.util.ArrayList;


public class exceptionTest {
    //我们这里想办法写一些测试用例，让其抛出异常
    public static void main(String[] args) {
        //初始化
        Manufacturer airConditonerManufacturer = new Manufacturer(1,"AirConditionerManufacturer","ZIGBEE, WIFI");
        Manufacturer lightManufacturer = new Manufacturer(2,"LightManufacturer","BLUETOOTH, WIFI");
        Manufacturer bathroomScaleManufacturer = new Manufacturer(3,"BathroomScaleManufacturer","WIFI");
        Manufacturer smartLockManufacturer = new Manufacturer(4,"SmartLockManufacturer","ZIGBEE, BLUETOOTH");

        Room livingRoom = new Room(1,"客厅",60);
        Room masterBedroom = new Room(2,"主卧",40);
        Room secondaryBedroom = new Room(3,"侧卧",30);

        Device airConditioner = new AirConditioner(1,"空调",airConditonerManufacturer);
        Device light = new LightBulb(2,"智能灯泡",lightManufacturer);
        Device bathroomScale = new BathroomScale(3,"智能体重秤",bathroomScaleManufacturer);
        Device smartLock = new SmartLock(4,"智能锁",smartLockManufacturer);

        AutomationScene morningRoutine = new AutomationScene(1,"Morning Routine","Start your day with comfort");
        AutomationScene nightRoutine = new AutomationScene(2,"Night Routine","Prepare your home for the night");
        AutomationScene awayMode = new AutomationScene(3,"Away Mode","Secure your home when you're away");

        User admin= new User(1, "admin", "admin", "admin@nwpu.edu.cn", true);
        Household household = new Household(1,"Building A335, Haitian Yuan Dormitory Area, Northwestern Polytechnical University");

        household.addRoom(livingRoom);
        household.addRoom(masterBedroom);
        household.addRoom(secondaryBedroom);
        household.addUser(admin);

        HomeSphereSystem system = HomeSphereSystem.getInstance();

        LogService logService = new LogService();
        SceneManagerService sceneManagerService = new SceneManagerService();

        List<Exception> exceptionList = new ArrayList<>();

        // 捕获无效用户异常InvalidUserException
        try {
            logService.log(system,"wrongUser", "wrongPassword");
        } catch (Exception e) {
            exceptionList.add(e);
        }

        // 捕获无效菜单项异常InvalidMenuOptionException
        try {
            LogMenu logMenu = new LogMenu();
            logMenu.select(system, "invalidOption");
        } catch (Exception e) {
            exceptionList.add(e);
        }

        // 捕获设备操作异常
        AutomationScene testScene = sceneManagerService.createScene(system, "测试场景", "用于测试异常");

        // InvalidTemperatureException
        try {
            sceneManagerService.addDeviceActionToScene(testScene, airConditioner, "setTemperature","40");
        } catch (Exception e) {
            exceptionList.add(e);
        }

        // InvalidBrightnessException
        try {
            sceneManagerService.addDeviceActionToScene(testScene, light, "setBrightness","1000");
        } catch (Exception e) {
            exceptionList.add(e);
        }


        // InvalidColorTemperatureException
        try {
            sceneManagerService.addDeviceActionToScene(testScene, light, "setColorTemperature","10000");
        } catch (Exception e) {
            exceptionList.add(e);
        }

        // 统一处理所有异常
        if(!exceptionList.isEmpty()) {
            System.out.println("捕获到以下异常：");
            for(Exception e : exceptionList) {
                System.out.println(e.getClass().getSimpleName() + ": " + e.getMessage());
                e.printStackTrace();
            }
        }
    }
}
