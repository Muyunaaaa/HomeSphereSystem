package model;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.annotation.JSONField;

/**
 * 智能体重秤类，继承自Device
 * 提供体重测量和电池监控功能
 *
 * @author 冯于洋
 * @version 1.0
 */
public class BathroomScale extends Device {
    /** 体重值（千克） */
    @JSONField(serialize = false)
    private double bodyMass = 0.0;
    /** 电池电量，范围0-100 */
    @JSONField(serialize = false)
    private int batteryLevel = 0;

    @Override
    public String formatToJsonString() {
        JSONObject obj = new JSONObject();
        obj.put("bodyMass", bodyMass);
        obj.put("deviceId", deviceId);
        obj.put("manufacturer", manufacturer);
        obj.put("name", deviceName);
        obj.put("online", isOnline);
        obj.put("powerStatus", powerStatus);
        obj.put("runningLogs", runningLogs);
        obj.put("batteryLevel", batteryLevel);
        return obj.toJSONString();
    }

    @Override
    public BathroomScale parseFromJsonString(String json) {
        JSONObject obj = JSON.parseObject(json);

        BathroomScale device = new BathroomScale();

        device.batteryLevel = obj.getIntValue("batteryLevel");
        device.deviceId = obj.getIntValue("deviceId");
        device.manufacturer = obj.getObject("manufacturer", Manufacturer.class);
        device.deviceName = obj.getString("name");
        device.isOnline = obj.getBoolean("online");
        device.powerStatus = obj.getBoolean("powerStatus");
        device.runningLogs = obj.getJSONArray("runningLogs").toJavaList(RunningLog.class);
        device.bodyMass = obj.getDouble("bodyMass");

        return device;
    }

    public BathroomScale() {}
    /**
     * 构造函数
     * @param name 体重秤名称
     * @param manufacturer 制造商
     */
    public BathroomScale(int id,String name,Manufacturer manufacturer) {
        super(id, name, manufacturer);
    }

    /**
     * 获取体重值
     * @return 体重值（千克）
     */
    public double getBodyMass() { return bodyMass; }
    
    /**
     * 获取电池电量
     * @return 电池电量（0-100）
     */
    public int getBatteryLevel() { return batteryLevel; }
    
    /**
     * 设置电池电量
     * @param battery 电池电量（0-100）
     * @throws IllegalArgumentException 如果电池电量不在0-100范围内
     */
    public void setBatteryLevel(int battery) { if (battery<0||battery>100) throw new IllegalArgumentException("0-100"); batteryLevel=battery; }
    public void setBodyMass(double bodyMass) { this.bodyMass = bodyMass; }

    @Override
    public String toString() {
        return "BathroomScale{" + super.toString() + ", bodyMass=" + bodyMass + ", battery=" + batteryLevel + "}";
    }
}
