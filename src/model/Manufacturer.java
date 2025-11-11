package model;

import com.alibaba.fastjson2.annotation.JSONField;
import factory.DeviceFactory;
import util.getNewID;

import java.util.ArrayList;
import java.util.List;

/**
 * 制造商类，表示智能家居设备的制造商
 * 包含制造商信息和设备列表
 * 
 * @author 冯于洋
 * @version 1.0
 */
public class Manufacturer {
    /** 制造商唯一标识符 */
    private int manufacturerId;
    /** 制造商名称 */
    private String name;
    /** 支持的连接协议列表 */
    private String protocols;
    /** 制造商生产的设备列表 */
    @JSONField(serialize = false)
    private List<Device> devices;

    /**
     * 连接协议枚举
     */
    public enum ConnectionProtocol {
        /** ZigBee协议 */
        ZIGBEE, 
        /** 蓝牙协议 */
        BLUETOOTH, 
        /** WiFi协议 */
        WIFI
    }

    /**
     * 默认构造函数，初始化制造商基本属性
     */
    public Manufacturer() {
        this.devices = new ArrayList<>();
    }

    /**
     * 带参数的构造函数
     * @param name 制造商名称
     * @param protocols 支持的协议列表
     */
    public Manufacturer(int manufacturerId,String name, String protocols) {
        this();
        this.manufacturerId = manufacturerId;
        this.name = name;
        if (protocols != null) this.protocols = protocols;
    }

    /**
     * 获取制造商ID
     * @return 制造商唯一标识符
     */
    public int getManufacturerId() { return manufacturerId; }
    
    /**
     * 获取制造商名称
     * @return 制造商名称
     */
    public String getName() { return name; }
    
    /**
     * 获取支持的协议列表
     * @return 协议列表
     */
    public String getProtocols() { return protocols; }
    
    /**
     * 获取设备列表
     * @return 设备列表
     */
    public List<Device> getDevices() { return devices; }

    /**
     * 设置制造商名称
     * @param name 制造商名称
     */
    public void setName(String name) { this.name = name; }
    
    /**
     * 设置支持的协议列表
     * @param protocols 协议列表
     */
    public void setProtocols(String protocols) { this.protocols = protocols; }
    
    /**
     * 设置设备列表
     * @param devices 设备列表
     */
    public void setDevices(List<Device> devices) { this.devices = devices; }

    /**
     * 向制造商添加设备
     * @param device 要添加的设备
     * 该方法不给包外使用，因为设备添加时需要同时设置设备的制造商属性，不能单独设置
     */
    void addDevice(Device device) {
        if(device == null) return;
        for(Device d : devices) if(d.equals(device)) return;
        devices.add(device);
    }

    void removeDevice(Device device) {
        devices.removeIf(d -> d.equals(device));
        device.setManufacturer(null);
    }

    /**
     * 使用工厂生成一个新设备并添加到制造商的设备列表中
     * @param deviceFactory
     * @param name
     * @return
     */
    public Device generateDevice(DeviceFactory deviceFactory, String name) {
        int newDeviceId = getNewID.getNewID(HomeSphereSystem.getInstance(), Device.class);
        Device device = deviceFactory.createDevice(newDeviceId, name, this);
        if (device != null) {
            this.addDevice(device);
        }
        return device;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Manufacturer manufacturer = (Manufacturer) o;
        return manufacturerId == manufacturer.manufacturerId;
    }

    @Override
    public String toString() {
        return "Manufacturer{manufacturerId=" + manufacturerId + ", name='" + name + "'}";
    }
}
