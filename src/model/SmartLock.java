package model;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.annotation.JSONField;

/**
 * 智能锁类，继承自Device
 * 提供门锁控制和电池监控功能
 *
 * @author 冯于洋
 * @version 1.0
 */
public class SmartLock extends Device {
    /** 门锁状态，true表示已锁定 */
    @JSONField(serialize = false)
    private boolean isLocked;
    /** 电池电量，范围0-100 */
    @JSONField(serialize = false)
    private int batteryLevel;

    @Override
    public String formatToJsonString() {
        JSONObject obj = new JSONObject();
        obj.put("isLocked", isLocked);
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
    public SmartLock parseFromJsonString(String json) {
        JSONObject obj = JSON.parseObject(json);

        SmartLock device = new SmartLock();

        device.isLocked = obj.getBoolean("isLocked");
        device.deviceId = obj.getIntValue("deviceId");
        device.manufacturer = obj.getObject("manufacturer", Manufacturer.class);
        device.deviceName = obj.getString("name");
        device.isOnline = obj.getBoolean("online");
        device.powerStatus = obj.getBoolean("powerStatus");
        device.runningLogs = obj.getJSONArray("runningLogs").toJavaList(RunningLog.class);
        device.batteryLevel = obj.getIntValue("batteryLevel");

        return device;
    }


    public SmartLock(){}
    /**
     * 构造函数
     * @param name 智能锁名称
     * @param m 制造商（未使用）
     * @throws IllegalArgumentException 如果电池电量不在0-100范围内
     */
    public SmartLock(int id,String name, Manufacturer m) {
        super(id, name, m);
        this.isLocked = true;
    }

    /**
     * 检查门锁是否已锁定
     * @return 门锁状态，true表示已锁定
     */
    public boolean isLocked() { return isLocked; }
    
    /**
     * 获取电池电量
     * @return 电池电量（0-100）
     */
    public int getBatteryLevel() { return batteryLevel; }

    /**
     * 设置门锁状态
     * @param locked 门锁状态，true表示锁定
     */
    public void setLocked(boolean locked) { isLocked = locked; }
    
    /**
     * 设置电池电量
     * @param battery 电池电量（0-100）
     * @throws IllegalArgumentException 如果电池电量不在0-100范围内
     */
    public void setBatteryLevel(int battery) { if (battery<0||battery>100) throw new IllegalArgumentException("0-100"); batteryLevel=battery; }

    /**
     * 切换门锁状态
     */
    public void toggleLocked() { isLocked = !isLocked; }

    @Override
    public String toString() {
        return "SmartLock{" + super.toString() + ", isLocked=" + isLocked + ", battery=" + batteryLevel + "}";
    }
}
