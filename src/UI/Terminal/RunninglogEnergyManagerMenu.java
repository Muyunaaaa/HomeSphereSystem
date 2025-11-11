package UI.Terminal;

import exception.InvalidMenuOptionException;
import model.HomeSphereSystem;
import service.EnergyReportingManagerService;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Date;

public class RunninglogEnergyManagerMenu extends Menu {
    private EnergyReportingManagerService energyReportingManagerService = new EnergyReportingManagerService();
    @Override
    public void display() {
        StringBuilder sb  = new StringBuilder();
        sb.append("=== 能耗管理 ===\n");
        sb.append("1. 查看设备运行日志\n");
        sb.append("2. 查看能耗报告\n");
        sb.append("3. 返回上级\n");
        sb.append("请选择操作：");
        System.out.print(sb);
    }

    @Override
    public void select(HomeSphereSystem homeSphereSystem, String option) {
        switch (option){
            case "1" -> {
                System.out.println(" ");
                energyReportingManagerService.lookupDeviceEnergyInfo(homeSphereSystem);
                nextMenu = this;
            }
            case "2" -> {
                System.out.println(" ");
                System.out.print("输入起始时间 (格式YYYY-MM-DD): ");
                String startStr = scanner.nextLine();
                System.out.print("输入结束时间 (格式YYYY-MM-DD): ");
                String endStr = scanner.nextLine();

                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

                LocalDate startLocal = LocalDate.parse(startStr, formatter);
                LocalDate endLocal = LocalDate.parse(endStr, formatter);

                Date startDate = Date.from(startLocal.atStartOfDay(ZoneId.systemDefault()).toInstant());
                Date endDate = Date.from(endLocal.atStartOfDay(ZoneId.systemDefault()).toInstant());

                energyReportingManagerService.lookupEnergyReporting(homeSphereSystem, startDate, endDate);
                nextMenu = this;
            }
            case "3" -> {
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
