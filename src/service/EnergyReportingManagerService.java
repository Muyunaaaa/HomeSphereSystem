package service;

import model.*;

import java.util.Date;

public class EnergyReportingManagerService {
    public EnergyReportingManagerService() {}
    public boolean lookupDeviceEnergyInfo(HomeSphereSystem homeSphereSystem) {
        if(homeSphereSystem == null) {
            System.out.println("HomeSphere系统未初始化，无法查看设备能耗信息。");
            System.out.println("");
            return false;
        }
        Household household = homeSphereSystem.getHousehold();
        for (Room room : household.getRooms()) {
            System.out.println("房间：" + room.getName());
            for(Device device : room.getDevices()) {
                StringBuilder sb = new StringBuilder();
                sb.append("  ID: ").append(device.getDeviceId()).append("\n");
                sb.append("  名称: ").append(device.getDeviceName()).append("\n");
                sb.append("  类型: ").append(device.getClass().getSimpleName()).append("\n");
                sb.append("  运行日志: ").append("\n");
                if(device.getRunningLogs() != null) {
                    if(!device.getRunningLogs().isEmpty()) {
                        for(RunningLog log : device.getRunningLogs()) {
                            sb.append(log.toString()).append("\n");
                        }
                    }
                }
                System.out.print(sb.toString());
            }
            System.out.println("-------------------");
        }
        System.out.println("");
        return true;
    }

    public String lookupEnergyReporting(HomeSphereSystem homeSphereSystem, Date startDate,Date endDate) {
        if(homeSphereSystem.displayEnergyReportings(startDate, endDate) == null){
            throw new IllegalArgumentException("请输入有效日期，且保证开始日期早于结束日期");
        }
        return homeSphereSystem.displayEnergyReportings(startDate, endDate);
    }
}
