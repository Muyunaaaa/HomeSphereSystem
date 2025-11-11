package model;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.annotation.JSONField;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.List;

/**
 * 智能灯泡类，继承自Device并实现EnergyReporting接口
 * 提供亮度调节和色温控制功能
 *
 * @author 冯于洋
 * @version 1.0
 */
public class LightBulb extends Device implements EnergyReporting{
    /** 亮度值，范围0-100 */
    @JSONField(serialize = false)
    private int brightness;
    /** 色温值 */
    @JSONField(serialize = false)
    private int colorTemp;

    @JSONField(serialize = false)
    private double power = 0.01;

    @Override
    public String formatToJsonString() {
        JSONObject obj = new JSONObject();
        obj.put("brightness", brightness);
        obj.put("deviceId", deviceId);
        obj.put("manufacturer", manufacturer);
        obj.put("name", deviceName);
        obj.put("online", isOnline);
        obj.put("power", getPower());
        obj.put("powerStatus", powerStatus);
        obj.put("runningLogs", runningLogs);
        obj.put("colorTemp", colorTemp);
        return obj.toJSONString();
    }

    @Override
    public LightBulb parseFromJsonString(String json) {
        JSONObject obj = JSON.parseObject(json);

        LightBulb device = new LightBulb();

        device.brightness = obj.getIntValue("brightness");
        device.deviceId = obj.getIntValue("deviceId");
        device.manufacturer = obj.getObject("manufacturer", Manufacturer.class);
        device.deviceName = obj.getString("name");
        device.isOnline = obj.getBoolean("online");
        device.power = obj.getDoubleValue("power");
        device.powerStatus = obj.getBoolean("powerStatus");
        device.runningLogs = obj.getJSONArray("runningLogs").toJavaList(RunningLog.class);
        device.colorTemp = obj.getIntValue("colorTemp");

        return device;
    }

    public LightBulb() {}
    /**
     * 构造函数
     * @param name 灯泡名称
     * @param manufacturer 制造商
     */
    public LightBulb(int id,String name, Manufacturer manufacturer) {
        super(id, name, manufacturer);
    }

    /**
     * 获取亮度值
     * @return 亮度值（0-100）
     */
    public int getBrightness() { return brightness; }
    
    /**
     * 设置亮度值
     * @param b 亮度值（0-100）
     * @throws IllegalArgumentException 如果亮度值不在0-100范围内
     */
    public void setBrightness(int b) { if (b<0||b>100) throw new IllegalArgumentException("0-100"); brightness=b; }
    
    /**
     * 获取色温值
     * @return 色温值
     */
    public int getColorTemp() { return colorTemp; }
    
    /**
     * 设置色温值
     * @param t 色温值
     */
    public void setColorTemp(int t) { colorTemp = t; }

    /**
     * 获取当前功率消耗
     * @return 功率值（千瓦）
     */
    @Override
    public double getPower() {
        return power;
    }

    /**
     * 获取指定时间段的能耗报告
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 能耗值（千瓦时）
     */
    @Override
    public double getReport(Date startTime, Date endTime) {
        List<RunningLog> logs = new ArrayList<>(this.getRunningLogs());
        logs.sort(Comparator.comparing(RunningLog::getDateTime));

        Date currentOnTime = null;
        long totalMillis = 0;

        for (RunningLog log : logs) {
            String event = log.getEvent().toLowerCase();

            if (event.contains("poweron")) {
                currentOnTime = log.getDateTime();
            }

            else if (event.contains("poweroff") && currentOnTime != null) {
                Date offTime = log.getDateTime();

                long overlap = Math.max(0, Math.min(offTime.getTime(), endTime.getTime())
                        - Math.max(currentOnTime.getTime(), startTime.getTime()));
                totalMillis += overlap;

                currentOnTime = null;
            }
        }

        // 如果最后设备仍处于开机状态，延续到 endTime
        if (currentOnTime != null) {
            long overlap = Math.max(0, endTime.getTime() - Math.max(currentOnTime.getTime(), startTime.getTime()));
            totalMillis += overlap;
        }

        double hours = totalMillis / 1000.0 / 3600.0;

        return hours * getPower();
    }

    @Override
    public String toString() {
        return "LightBulb{" + super.toString() + ", brightness=" + brightness + ", colorTemp=" + colorTemp + "}";
    }
}
