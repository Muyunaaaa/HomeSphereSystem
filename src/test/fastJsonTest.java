package test;

import Formatter.JsonRunningLogFormatter;
import model.*;
import model.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class fastJsonTest {
    public static Household createHousehold() throws ParseException {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

        // 创建厂家
        Manufacturer airConditionerManufacturer = new Manufacturer(1, "AirConditionerManufacturer", "ZIGBEE, WIFI");
        Manufacturer lightManufacturer = new Manufacturer(2, "LightManufacturer", "BLUETOOTH, WIFI");
        Manufacturer bathroomScaleManufacturer = new Manufacturer(3, "BathroomScaleManufacturer", "WIFI");
        Manufacturer smartLockManufacturer = new Manufacturer(4, "SmartLockManufacturer", "ZIGBEE, BLUETOOTH");

        // 创建房间
        Room livingRoom = new Room(1, "客厅", 60);
        Room masterBedroom = new Room(2, "主卧", 40);
        Room secondaryBedroom = new Room(3, "次卧", 30);

        // 创建设备
        Device airConditioner = new AirConditioner(1205, "客厅空调", airConditionerManufacturer);
        Device ceilingLight = new LightBulb(2876, "客厅吸顶灯", lightManufacturer);
        Device smartLock = new SmartLock(2278, "智能门锁", smartLockManufacturer);
        Device masterAC = new AirConditioner(2929, "主卧空调", airConditionerManufacturer);
        Device masterLight = new LightBulb(8561, "主卧灯", lightManufacturer);
        Device secondaryAC = new AirConditioner(2214, "次卧空调", airConditionerManufacturer);
        Device secondaryLight = new LightBulb(1637, "次卧灯", lightManufacturer);

        // 添加运行日志示例
        airConditioner.addRunningLog(new RunningLog(sdf.parse("2025-10-01 13:07:26"), "powerOn", RunningLog.Type.INFO, ""));
        airConditioner.addRunningLog(new RunningLog(sdf.parse("2025-10-01 13:07:26"), "setTargetTemp: 26.0", RunningLog.Type.INFO, ""));
        airConditioner.addRunningLog(new RunningLog(sdf.parse("2025-10-01 13:07:45"), "powerOff", RunningLog.Type.INFO, ""));

        ceilingLight.addRunningLog(new RunningLog(sdf.parse("2025-10-01 13:07:26"), "powerOn", RunningLog.Type.INFO, ""));
        ceilingLight.addRunningLog(new RunningLog(sdf.parse("2025-10-01 13:07:26"), "setBrightness: 20", RunningLog.Type.INFO, ""));
        ceilingLight.addRunningLog(new RunningLog(sdf.parse("2025-10-01 13:07:26"), "setColorTemp: 3000", RunningLog.Type.INFO, ""));
        ceilingLight.addRunningLog(new RunningLog(sdf.parse("2025-10-01 13:07:45"), "powerOff", RunningLog.Type.INFO, ""));

        smartLock.addRunningLog(new RunningLog(sdf.parse("2025-10-01 13:07:45"), "setLocked: locked", RunningLog.Type.INFO, ""));

        masterAC.addRunningLog(new RunningLog(sdf.parse("2025-10-01 13:05:53"), "powerOn", RunningLog.Type.INFO, ""));
        masterAC.addRunningLog(new RunningLog(sdf.parse("2025-10-01 13:05:53"), "setTargetTemp: 26.0", RunningLog.Type.INFO, ""));
        masterAC.addRunningLog(new RunningLog(sdf.parse("2025-10-01 13:07:45"), "powerOff", RunningLog.Type.INFO, ""));

        masterLight.addRunningLog(new RunningLog(sdf.parse("2025-10-01 13:05:53"), "powerOn", RunningLog.Type.INFO, ""));
        masterLight.addRunningLog(new RunningLog(sdf.parse("2025-10-01 13:07:45"), "powerOff", RunningLog.Type.INFO, ""));

        secondaryAC.addRunningLog(new RunningLog(sdf.parse("2025-10-01 13:05:53"), "powerOn", RunningLog.Type.INFO, ""));
        secondaryAC.addRunningLog(new RunningLog(sdf.parse("2025-10-01 13:05:53"), "setTargetTemp: 26.0", RunningLog.Type.INFO, ""));
        secondaryAC.addRunningLog(new RunningLog(sdf.parse("2025-10-01 13:07:45"), "powerOff", RunningLog.Type.INFO, ""));

        secondaryLight.addRunningLog(new RunningLog(sdf.parse("2025-10-01 13:05:53"), "powerOn", RunningLog.Type.INFO, ""));
        secondaryLight.addRunningLog(new RunningLog(sdf.parse("2025-10-01 13:07:45"), "powerOff", RunningLog.Type.INFO, ""));

        // 将设备加入房间
        livingRoom.addDevice(airConditioner);
        livingRoom.addDevice(ceilingLight);
        livingRoom.addDevice(smartLock);

        masterBedroom.addDevice(masterAC);
        masterBedroom.addDevice(masterLight);

        secondaryBedroom.addDevice(secondaryAC);
        secondaryBedroom.addDevice(secondaryLight);

        // 创建用户和房屋
        User admin = new User(1, "admin", "admin", "admin@nwpu.edu.cn", true);
        Household household = new Household(1, "友谊西路127号");
        household.addUser(admin);
        household.setAdmin(admin);

        // 添加房间
        household.addRoom(livingRoom);
        household.addRoom(masterBedroom);
        household.addRoom(secondaryBedroom);

        return household;
    }

    public static void main(String[] args) {
        try {
            JsonRunningLogFormatter jsonRunningLogFormatter = new JsonRunningLogFormatter();
            System.out.print(jsonRunningLogFormatter.format(fastJsonTest.createHousehold()));
        }catch(Exception e){
            e.printStackTrace();
        }
    }
}
