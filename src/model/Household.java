package model;

import com.alibaba.fastjson2.annotation.JSONField;

import java.util.ArrayList;
import java.util.List;

/**
 * 家庭类，表示智能家居系统中的一个家庭单位
 * 包含家庭成员、房间和自动化场景的管理
 *
 * @author 冯于洋
 * @version 1.0
 */
public class Household {

    /** 家庭唯一标识符 */
    @JSONField(ordinal = 1)
    private int householdId;
    /** 家庭地址 */
    @JSONField(ordinal = 2)
    private String address;
    /** 成员列表 */
    @JSONField(serialize = false)
    private List<User> users;
    /** 房间列表 */
    @JSONField(ordinal = 3)
    private List<Room> rooms;
    /** 自动化场景列表 */
    @JSONField(serialize = false)
    private List<AutomationScene> autoScenes;
    /** 管理员 */
    @JSONField(serialize = false)
    private User admin;

    /**
     * 默认构造函数，初始化家庭基本属性
     */
    public Household() {
        this.users = new ArrayList<>();
        this.rooms = new ArrayList<>();
        this.autoScenes = new ArrayList<>();
    }

    /**
     * 带地址的构造函数
     * @param address 家庭地址
     */
    public Household(int householdId, String address) {
        this();
        this.householdId = householdId;
        this.address = address;
    }

    /**
     * 获取家庭ID
     * @return 家庭唯一标识符
     */
    public int getHouseholdId() { return householdId; }
    
    /**
     * 获取家庭地址
     * @return 家庭地址
     */
    public String getAddress() { return address; }
    
    /**
     * 获取成员列表
     * @return 成员列表
     */
    public List<User> getUsers() { return users; }
    
    /**
     * 获取房间列表
     * @return 房间列表
     */
    public List<Room> getRooms() { return rooms; }

    public User getAdmin() { return admin; }
    
    /**
     * 获取自动化场景列表
     * @return 自动化场景列表
     */
    public List<AutomationScene> getAutoScenes() { return autoScenes; }

    /**
     * 设置家庭地址
     * @param address 家庭地址
     */
    public void setAddress(String address) { this.address = address; }

    /**
     * 向家庭添加用户
     * @param user 要添加的用户
     * @throws IllegalArgumentException 如果用户为null
     */
    public void addUser(User user) {
        if (user == null) throw new IllegalArgumentException("User cannot be null.");
        if (users.contains(user)) {return;}
        if (user.isAdmin()) {
            this.setAdmin(user);
            user.setLoginPassword("admin");
        }
        users.add(user);
    }

    /**
     * 从家庭移除用户
     * @param Userid 要移除的用户ID
     */
    public void removeUser(int Userid) {
        for (User user : users) {
            if (user.getUserId() == Userid) {
                users.remove(user);
                break;
            }
        }
    }


    /**
     * 向家庭添加房间
     * @param room 要添加的房间
     * @throws IllegalArgumentException 如果房间为null
     */
    public void addRoom(Room room) {
        if (room == null) throw new IllegalArgumentException("Room cannot be null.");
        boolean isRoomFound = false;
        for(Room r : rooms){
            if(r.getRoomId() == room.getRoomId()){
                isRoomFound = true;
            }
        }
        if(!isRoomFound) {
            rooms.add(room);
        }
    }

    /**
     * 从家庭移除房间
     * @param roomId 要移除的房间ID
     */
    public void removeRoom(int roomId) {
        rooms.removeIf(r -> r.getRoomId() == roomId);
    }

    /**
     * 向家庭添加自动化场景
     * @param scene 要添加的自动化场景
     */
    public void addAutoScene(AutomationScene scene) {
        if (scene == null) return;
        boolean isAutoSceneFound = false;
        for(AutomationScene s : autoScenes){
            if(s.getSceneld() == scene.getSceneld()){
                isAutoSceneFound = true;
            }
        }
        if(!isAutoSceneFound) {
            autoScenes.add(scene);
        }
    }

    /**
     * 从家庭移除自动化场景
     * @param sceneId 要移除的场景ID
     */
    public void removeAutoScene(int sceneId) {
        autoScenes.removeIf(s -> s.getSceneld() == sceneId);
    }

    /**
     * 根据ID查找自动化场景
     * @param sceneId 场景ID
     * @return 找到的自动化场景，如果未找到返回null
     */
    public AutomationScene findAutoSceneById(int sceneId) {
        for (AutomationScene s : autoScenes) {
            if (s.getSceneld() == sceneId) return s;
        }
        return null;
    }

    public User findUserById(int userId) {
        for (User u : users) {
            if (u.getUserId() == userId) return u;
        }
        return null;
    }

    public Room findRoomById(int roomId) {
        for (Room r : rooms) {
            if (r.getRoomId() == roomId) return r;
        }
        return null;
    }

    public Device findDeviceById(int deviceId) {
        for (Room r : rooms) {
            for (Device d : r.getDevices()) {
                if (d.getDeviceId() == deviceId) return d;
            }
        }
        return null;
    }
    /**
     * 获取家庭中所有房间的设备列表
     * @return 设备列表
     */
    @JSONField(serialize = false)
    public List<Device> getDevices() {
        List<Device> devices = new ArrayList<>();
        for(Room r : rooms) {
            devices.addAll(r.getDevices());
        }
        return devices;
    }

    /**
     * 列出家庭中所有设备
     */
    public List<Device> listAllDevices() {
        List<Device> all = new ArrayList<>();
        for (Room r : rooms) {
            all.addAll(r.getDevices());
        }
        for (Device d : all) {
            System.out.println("- " + d.getDeviceName() + " (" + "Online:" + d.isOnline + ")");
        }
        return all;
    }

    /**
     * 设置管理员
     * @param admin 管理员用户
     * @throws IllegalArgumentException 如果管理员为null
     */
    public void setAdmin(User admin) {
        if (admin == null) throw new IllegalArgumentException("Admin cannot be null.");
        if(this.admin != null){
            this.admin.toggleAdmin();
        }
        this.admin = admin;
        if(!admin.isAdmin()){
            admin.toggleAdmin();
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Household household = (Household) o;
        return householdId == household.householdId;
    }

    @Override
    public String toString() {
        return "Household{householdId=" + householdId + ", address='" + address + "'}";
    }
}
