package Formatter;

import org.dom4j.Document;
import org.dom4j.DocumentHelper;
import org.dom4j.Element;
import model.*;
import org.dom4j.io.OutputFormat;
import org.dom4j.io.XMLWriter;

import java.io.StringWriter;

public class XmlRunningLogFormatter implements RunningLogFormatter {
    @Override
    public String format(Household household) {
        try {
            Document document = DocumentHelper.createDocument();

            // 根节点 <household householdId="1" address="友谊西路127号">
            Element root = document.addElement("household");
            root.addAttribute("householdId", String.valueOf(household.getHouseholdId()));
            root.addAttribute("address", household.getAddress());

            // <rooms>
            Element roomsElement = root.addElement("rooms");
            for (Room room : household.getRooms()) {
                // <room roomId="1" roomName="客厅">
                Element roomElement = roomsElement.addElement("room");
                roomElement.addAttribute("roomId", String.valueOf(room.getRoomId()));
                roomElement.addAttribute("roomName", room.getName());

                // <devices>
                Element devicesElement = roomElement.addElement("devices");
                for (Device device : room.getDevices()) {
                    // <device deviceId="1205" deviceName="空调">
                    Element deviceElement = devicesElement.addElement("device");
                    deviceElement.addAttribute("deviceId", String.valueOf(device.getDeviceId()));
                    deviceElement.addAttribute("deviceName", device.getDeviceName());

                    // === 新增部分：添加 runningLogs 与 runningLog ===
                    Element runningLogsElement = deviceElement.addElement("runningLogs");
                    for (RunningLog log : device.getRunningLogs()) {
                        Element runningLogElement = runningLogsElement.addElement("runningLog");
                        runningLogElement.addAttribute("dateTime", log.getFormattedDateTime());
                        runningLogElement.addAttribute("event", log.getEvent());
                        runningLogElement.addAttribute("type", log.getType().toString());
                        runningLogElement.addAttribute("note", log.getNote());
                    }
                }
            }

            // 设置输出格式（带 XML 声明）
            OutputFormat format = OutputFormat.createPrettyPrint();
            format.setEncoding("UTF-8");

            // 输出为字符串
            StringWriter sw = new StringWriter();
            XMLWriter writer = new XMLWriter(sw, format);
            writer.write(document);
            writer.close();

            return sw.toString();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
