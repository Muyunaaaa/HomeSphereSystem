package Formatter;

import model.Device;
import model.Household;
import model.Room;
import model.RunningLog;

public class HtmlRunningLogFormatter implements RunningLogFormatter{
    @Override
    public String format(Household household) {
        StringBuilder sb = new StringBuilder();

        //固定 HTML 头部部分
        sb.append("""
            <html>
            <head>
                <meta charset="UTF-8">
                <style>
                    table,
                    th,
                    td {
                        border: 1px solid black;
                        border-collapse: collapse;
                    }
                </style>
            </head>
            <body>
            """);

        //系统与家庭信息
        sb.append("\t<p>智能家居生态系统\"HomeSphere\" v3.0</p>\n");
        sb.append("\t<p>householdId：").append(household.getHouseholdId())
                .append("， address：").append(household.getAddress()).append("</p>\n");

        //房间循环
        sb.append("\t<ul>\n");
        for (Room room : household.getRooms()) {
            sb.append("\t\t<li>roomId：").append(room.getRoomId())
                    .append("， roomName：").append(room.getName()).append("</li>\n");

            //每个房间的设备循环
            for (Device device : room.getDevices()) {
                sb.append("""
                    \t\t<table>
                        \t\t<tr>
                            \t\t<th>deviceId</th>
                            \t\t<td>""").append(device.getDeviceId()).append("</td>\n")
                        .append("\t\t\t\t<th>deviceName</th>\n\t\t\t\t<td>")
                        .append(device.getDeviceName()).append("</td>\n\t\t\t</tr>\n")
                        .append("\t\t\t<tr>\n\t\t\t\t<th colspan=\"4\">runningLogs：</th>\n\t\t\t</tr>\n")
                        .append("\t\t\t<td colspan=\"4\">\n\t\t\t\t<ul>\n");

                //每个设备的运行日志循环
                for (RunningLog log : device.getRunningLogs()) {
                    sb.append("\t\t\t\t\t<li>")
                            .append(log.getFormattedDateTime()).append(", ")
                            .append(log.getEvent()).append(", ")
                            .append(log.getType()).append(", ")
                            .append(log.getNote() == null ? "" : log.getNote())
                            .append("</li>\n");
                }

                sb.append("\t\t\t\t</ul>\n\t\t\t</td>\n\t\t</table>\n\t\t</p>\n");
            }
            sb.append("\t\t</p>\n");
        }
        sb.append("\t</ul>\n");

        //固定 HTML 结尾
        sb.append("""
            </body>
            </html>
            """);

        return sb.toString();
    }
}
