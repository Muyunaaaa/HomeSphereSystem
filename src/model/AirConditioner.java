package model;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Collection;
import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.annotation.JSONField;

/**
 * 空调类，继承自Device并实现EnergyReporting接口
 * 提供温度控制和能耗监控功能
 * 
 * @author 冯于洋
 * @version 1.0
 */
public class AirConditioner extends Device implements EnergyReporting{
    /** 当前温度 */
    @JSONField(serialize = false)
    private double currTemp;
    /** 目标温度 */
    @JSONField(serialize = false)
    private double targetTemp;
    /** 功率 */
    @JSONField(serialize = false)
    private double power = 1.0;

    public AirConditioner() {}

    @Override
    public String formatToJsonString() {
        JSONObject obj = new JSONObject();
        obj.put("currTemp", currTemp);
        obj.put("deviceId", deviceId);
        obj.put("manufacturer", manufacturer);
        obj.put("name", deviceName);
        obj.put("online", isOnline);
        obj.put("power", getPower());
        obj.put("powerStatus", powerStatus);
        obj.put("runningLogs", runningLogs);
        obj.put("targetTemp", targetTemp);
        return obj.toJSONString();
    }

    @Override
    public AirConditioner parseFromJsonString(String json) {
        JSONObject obj = JSON.parseObject(json);

        AirConditioner ac = new AirConditioner();

        ac.currTemp = obj.getDouble("currTemp");
        ac.deviceId = obj.getIntValue("deviceId");
        ac.manufacturer = obj.getObject("manufacturer", Manufacturer.class);
        ac.deviceName = obj.getString("name");
        ac.isOnline = obj.getBoolean("online");
        ac.setPowerValue(obj.getDouble("power"));
        ac.powerStatus = obj.getBoolean("powerStatus");
        ac.runningLogs = obj.getJSONArray("runningLogs").toJavaList(RunningLog.class);
        ac.targetTemp = obj.getDouble("targetTemp");

        return ac;
    }

    /**
     * 构造函数
     * @param name 空调名称
     * @param manufacturer 制造商
     */
    public AirConditioner(int id,String name, Manufacturer manufacturer) {
        super(id, name, manufacturer);
    }

    @JSONField(serialize = false)
    public double getPowerValue() {
        return power;
    }

    public void setPowerValue(double power) {
        this.power = power;
    }
    /**
     * 获取当前温度
     * @return 当前温度
     */
    public double getCurrTemp() { return currTemp; }
    
    /**
     * 获取目标温度
     * @return 目标温度
     */
    public double getTargetTemp() { return targetTemp; }
    
    /**
     * 设置目标温度
     * @param t 目标温度
     */
    public void setTargetTemp(double t) { this.targetTemp = t; }

    /**
     * 设置当前温度
     * @param t 当前温度
     */
    public void setCurrTemp(double t) { this.currTemp = t; }


    @Override
    public String toString() {
        return "AirConditioner{" + super.toString() + ", currentTemp=" + currTemp + ", targetTemp=" + targetTemp + "}";
    }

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
        Collection<RunningLog> rawLogs = this.getRunningLogs();
        if (rawLogs == null || rawLogs.isEmpty()) {
            return 0; // 没有日志，能耗为0
        }

        // 将日志转换为列表并排序
        List<RunningLog> logs = new ArrayList<>(rawLogs);
        logs.sort(Comparator.comparing(RunningLog::getDateTime));

        Date currentOnTime = null; // 当前开机时间
        long totalMillis = 0;      // 总开机毫秒数

        for (RunningLog log : logs) {
            String event = log.getEvent().toLowerCase(); // 统一小写
            Date logTime = log.getDateTime();

            if (event.contains("poweron")) {
                currentOnTime = logTime;
            }
            else if ((event.contains("poweroff") && currentOnTime != null)) {
                Date offTime = logTime;

                // 计算开机区间与输入区间的重叠毫秒数
                long overlap = Math.max(0,
                        Math.min(offTime.getTime(), endTime.getTime())
                                - Math.max(currentOnTime.getTime(), startTime.getTime()));
                totalMillis += overlap;

                // 清空开机标记
                currentOnTime = null;
            }
        }

        // 如果最后设备仍处于开机状态
        if (currentOnTime != null) {
            Date now = new Date();
            // 取 endTime 和 now 中较早的作为有效结束时间
            Date effectiveEndTime = endTime.before(now) ? endTime : now;

            long overlap = Math.max(0, effectiveEndTime.getTime() - Math.max(currentOnTime.getTime(), startTime.getTime()));
            totalMillis += overlap;
        }

        // 毫秒 → 小时
        double hours = totalMillis / 1000.0 / 3600.0;

        // 乘以设备功率得到能耗
        return hours * getPower();
    }

}
