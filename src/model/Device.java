package model;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.annotation.JSONField;

import java.util.ArrayList;
import java.util.List;

/**
 * 设备抽象基类，定义了智能家居设备的基本属性和行为
 * 所有具体的设备类型都应该继承此类
 *
 * @author 冯于洋
 * @version 1.0
 */
public abstract class Device{
    /** 设备唯一标识符 */
    @JSONField(ordinal = 1)
    protected int deviceId;
    /** 设备名称 */
    @JSONField(ordinal = 2)
    protected String deviceName;
    /** 设备在线状态 */
    @JSONField(serialize = false)
    protected boolean isOnline;
    /** 设备电源状态 */
    @JSONField(serialize = false)
    protected boolean powerStatus;
    /** 设备运行日志列表 */
    @JSONField(ordinal = 3)
    protected List<RunningLog> runningLogs = new ArrayList<RunningLog>();
    //新增：厂家
    @JSONField(serialize = false)
    protected Manufacturer manufacturer;

    /**
     * 默认构造函数，初始化设备基本属性
     */
    public Device() {
        this.isOnline = false;
        this.powerStatus = false;
    }

    /**
     * 带名称的构造函数
     * @param name 设备名称
     */
    public Device(int deviceId, String name,Manufacturer manufacturer) {
        this();
        this.deviceId = deviceId;
        this.deviceName = name;
        this.manufacturer = manufacturer;
        manufacturer.addDevice(this);
    }

    /**
     * 获取设备ID
     * @return 设备唯一标识符
     */
    public int getDeviceId() { return deviceId; }
    
    /**
     * 获取设备名称
     * @return 设备名称
     */
    public String getDeviceName() { return deviceName; }
    
    /**
     * 检查设备是否在线
     * @return 在线状态
     */
    public boolean isOnline() { return isOnline; }
    
    /**
     * 获取设备电源状态
     * @return 电源状态
     */
    public boolean isPowerStatus() { return powerStatus; }

    public void addRunningLog(RunningLog log) {
        if (runningLogs == null) {
            throw new IllegalStateException("Running logs list is not initialized.");
        }
        this.runningLogs.add(log);
    }

    public void setDeviceId(int deviceId) { this.deviceId = deviceId; }
    public void setDeviceName(String deviceName) { this.deviceName = deviceName; }
    public void setOnline(boolean online) { isOnline = online; }
    /**
     * 获取设备运行日志列表
     * @return 运行日志列表
     */
    public List<RunningLog> getRunningLogs() { return runningLogs; }

    public Manufacturer getManufacturer() { return manufacturer; }

    public void setManufacturer(Manufacturer manufacturer) {
        this.manufacturer = manufacturer;
    }

    /**
     * 开启设备电源
     */
    public void powerOn() {
        this.powerStatus = true;
        this.isOnline = true;
    }

    /**
     * 关闭设备电源
     */
    public void powerOff() {
        this.powerStatus = false;
        // 可以决定是否同时下线
        this.isOnline = false;
    }

    public abstract String formatToJsonString();

    public abstract Device parseFromJsonString(String json);

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Device device = (Device) o;
        return deviceId == device.deviceId;
    }

    @Override
    public String toString() {
        return "deviceId=" + deviceId + ", name='" + deviceName + "', isOnline=" + isOnline + ", powerStatus=" + powerStatus + ", manufacturerId=" + manufacturer.getManufacturerId();
    }
}
