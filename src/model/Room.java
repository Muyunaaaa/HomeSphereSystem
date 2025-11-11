package model;

import com.alibaba.fastjson2.annotation.JSONField;

import java.util.ArrayList;
import java.util.List;

/**
 * 房间类，表示智能家居系统中的房间
 * 包含房间的基本信息和设备列表
 *
 * @author 冯于洋
 * @version 1.0
 */
public class Room {
    /** 房间唯一标识符 */
    @JSONField(ordinal = 1)
    private int roomId;
    /** 房间名称 */
    @JSONField(ordinal = 2)
    private String name;
    /** 房间面积 */
    @JSONField(serialize = false)
    private double area;
    /** 房间内的设备列表 */
    @JSONField(ordinal = 3)
    private List<Device> devices;

    /**
     * 默认构造函数，初始化房间基本属性
     */
    public Room() {
        this.devices = new ArrayList<>();
    }

    /**
     * 带参数的构造函数
     * @param name 房间名称
     * @param area 房间面积
     */
    public Room(int id,String name, double area) {
        this();
        this.roomId = id;
        this.name = name;
        this.area = area;
    }

    /**
     * 获取房间ID
     * @return 房间唯一标识符
     */
    public int getRoomId() { return roomId; }
    
    /**
     * 获取房间名称
     * @return 房间名称
     */
    public String getName() { return name; }
    
    /**
     * 获取房间面积
     * @return 房间面积
     */
    public double getArea() { return area; }
    
    /**
     * 获取房间内的设备列表
     * @return 设备列表
     */
    public List<Device> getDevices() { return devices; }

    /**
     * 向房间添加设备
     * @param device 要添加的设备
     * @throws IllegalArgumentException 如果设备为null
     */
    public boolean addDevice(Device device) {
        if (device == null) throw new IllegalArgumentException("Device cannot be null.");
        if (devices.contains(device)) return false;

        devices.add(device);
        return true;
    }

    /**
     * 从房间移除设备
     * @param deviceId 要移除的设备ID
     */
    public boolean removeDevice(int deviceId) {
        return devices.removeIf(d -> d.getDeviceId() == deviceId);
    }

    /**
     * 根据ID查找设备
     * @param deviceId 设备ID
     * @return 找到的设备，如果未找到返回null
     */
    public Device findDeviceById(int deviceId) {
        for (Device d : devices) if (d.getDeviceId() == deviceId) return d;
        return null;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Room room = (Room) o;
        return roomId == room.roomId;
    }

    @Override
    public String toString() {
        return "Room{roomId=" + roomId + ", name='" + name + "', area=" + area + "}";
    }
}
