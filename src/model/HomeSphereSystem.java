package model;

import exception.InvalidUserException;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * 智能家居系统主类，采用单例模式
 * 管理系统中的所有用户、家庭、设备和自动化场景
 *
 * <p>该类负责：
 * <ul>
 *   <li>维护当前家庭（Household）对象</li>
 *   <li>管理当前登录用户</li>
 *   <li>提供用户登录、登出与注册接口</li>
 *   <li>提供展示用户、房间、设备与能耗报告的便捷方法</li>
 *   <li>允许手动触发自动化场景</li>
 * </ul>
 *
 * @author 冯于洋
 * @version 1.0
 */
public class HomeSphereSystem {
    /** 绑定到系统的家庭对象，可能为 null */
    private Household household;
    /** 当前已登录的用户，未登录时为 null */
    private User currentUser;

    private List<Manufacturer> manufacturers = new ArrayList<Manufacturer>();;
    /** 单例实例 */
    private volatile static HomeSphereSystem instance;


    public List<Manufacturer> getManufacturers() {
        return manufacturers;
    }

    public void setManufacturers(List<Manufacturer> manufacturers) {
        this.manufacturers = manufacturers;
    }

    public void addManufacturer(Manufacturer manufacturer) {
        this.manufacturers.add(manufacturer);
    }

    public void removeManufacturer(Manufacturer manufacturer) {
        this.manufacturers.remove(manufacturer);
    }

    public Manufacturer findManufacturerById(int id) {
        for (Manufacturer m : manufacturers) {
            if (m.getManufacturerId() == id) {
                return m;
            }
        }
        return null;
    }

    /**
     * 构造函数，初始化系统状态。
     * 该构造方法为包级访问（默认），用于在包内控制实例化策略。
     */
    private HomeSphereSystem(Household household) {
        this.household = household;
        currentUser = null;
    }

    /**
     * 私有构造函数，防止外部实例化。
     */
    private HomeSphereSystem() {}

    /**
     * 获取 HomeSphereSystem 的单例实例。
     * synchronized 块确保线程安全的懒加载。
     * 两次判断 instance 是否为 null 避免不必要的同步开销。
     * 如果实例不存在，则创建一个新的实例。
     * @return
     */
    public static HomeSphereSystem getInstance() {
        if(instance == null){
            synchronized (HomeSphereSystem.class){
                if(instance == null){
                    instance = new HomeSphereSystem();
                }
            }
        }
        return instance;
    }

    /**
     * 获取当前挂载的家庭对象。
     *
     * @return 当前的 Household 对象，可能为 null
     */
    public Household getHousehold() {return household;}

    public void setCurrentUser(User currentUser) {
        this.currentUser = currentUser;
    }
    /**
     * 设置当前挂载的家庭对象。
     *
     * @param household 要绑定到系统的 Household 实例，传入 null 表示解除绑定
     */
    public void setHousehold(Household household) {this.household = household;}

    /**
     * 使用用户名和密码进行登录。如果匹配成功，设置 currentUser 为对应用户。
     *
     * <p>注意：方法内部遍历 household 中的用户列表进行匹配；如果 household 为 null 或未包含用户，则不会登录成功。
     * 该方法不会抛出异常，而是通过设置 currentUser 为匹配到的用户来表示登录成功。
     *
     * @param loginName 登录用户名（非 null 推荐）
     * @param loginPassword 登录密码（非 null 推荐）
     */
    public boolean login(String loginName, String loginPassword) throws InvalidUserException {
        try{
            if (household == null) return false;
            for (User u : household.getUsers()) {
                if (u.getUserName() != null && u.getUserName().equals(loginName)
                        && u.getLoginPassword() != null && u.getLoginPassword().equals(loginPassword)) {
                    currentUser = u;
                    return true;
                }
            }
            throw new InvalidUserException("用户名不存在或密码错误");
        } catch (InvalidUserException e){
            throw e;
        }
    }

    /**
     * 注销当前登录用户。调用后 getCurrentUser() 将返回 null。
     */
    public void logoff() {
        currentUser = null;
    }

    /**
     * 在当前家庭中注册一个新用户并返回该用户实例。
     *
     * <p>注册流程：
     * <ol>
     *   <li>检查 loginName 是否已存在，若存在则抛出 IllegalArgumentException</li>
     *   <li>为新用户分配一个最小未被占用的整型 ID</li>
     *   <li>创建 User 对象并加入 household 的用户列表</li>
     * </ol>
     *
     * @param loginName 登录用户名（不能为空且在同一 household 中唯一）
     * @param loginPassword 登录密码
     * @param userName 用户真实姓名
     * @param phoneNumber 用户手机号码
     * @return 新创建的 User 对象
     * @throws IllegalArgumentException 如果 loginName 已存在或 household 为 null
     */
//    public User register(String loginName, String loginPassword, String userName, String phoneNumber) {
//        if (household == null) throw new IllegalArgumentException("household not found");
//        for (User u : household.getUsers()) {
//            if (u.getUserName() != null && u.getUserName().equals(loginName)) {
//                throw new IllegalArgumentException("loginName already exists");
//            }
//        }
//        int targetid = 1;
//        for (User u : household.getUsers()) {
//            if(u.getUserId() != targetid) break;
//            targetid++;
//        }
//        User u = new User(targetid,loginName, loginPassword, userName, phoneNumber);
//        household.getUsers().add(u);
//        return u;
//    }

    /**
     * 获取当前已登录用户。
     *
     * @return 当前登录用户；如果未登录则返回 null
     */
    public User getCurrentUser() { return currentUser; }


    /**
     * 在控制台打印当前家庭中的所有用户信息。
     * 如果 household 为 null，则打印错误提示并返回。
     */
    public void displayUsers() {
        if (household == null) {
            System.out.println("Household not found");
            System.out.println("");
            return;
        }
        if(household.getUsers().size() == 0) {
            System.out.println("家庭中未有成员");
            System.out.println("");
            return;
        }
        System.out.println("=== 家庭成员列表 ===");
        for (User u : household.getUsers()) {
            StringBuilder sb = new StringBuilder();
            sb.append("ID: ").append(u.getUserId()).append("\n");
            sb.append("用户名: ").append(u.getUserName()).append("\n");
            sb.append("邮箱: ").append(u.getemail()).append("\n");
            sb.append("管理员: ").append(u.isAdmin() ? "是" : "否").append("\n");
            sb.append("--------------------");
            System.out.println(sb.toString());
        }
        System.out.println("");
    }

    /**
     * 在控制台打印当前家庭中的所有房间信息。
     * 如果 household 为 null，则打印错误提示并返回。
     */
    public void displayRooms() {
        if (household == null) {
            System.out.println("Household not found");
            System.out.println("");
            return;
        }
        System.out.println("Rooms in household " + household.getHouseholdId() + ":");
        for (Room r : household.getRooms()) {
            System.out.println(r.toString());
        }
        System.out.println("");
    }

    /**
     * 在控制台打印当前家庭中的所有设备信息（遍历房间并输出其中设备）。
     * 如果 household 为 null，则打印错误提示并返回。
     */
    public boolean displayDevices() {
        if (household == null) {
            System.out.println("Household not found");
            System.out.println("");
            return false;
        }
        if (household.getDevices().isEmpty()) {
            System.out.println("系统中无设备");
            System.out.println("");
            return false;
        }
        System.out.println("=== 设备列表 ===");
        StringBuilder sb = new StringBuilder();
        for (Room r : household.getRooms()) {
            sb.append("房间:").append(r.getName()).append("\n");
            for (Device d : r.getDevices()) {
                sb.append("  ").append(d.toString()).append("\n");
            }
            sb.append("--------------------\n");
        }
        System.out.println(sb.toString());
        return true;
    }

    public boolean displayAutoScenes() {
        if (household == null) {
            System.out.println("Household not found");
            System.out.println("");
            return false;
        }
        if (household.getAutoScenes().size() == 0) {
            System.out.println("系统中无自动化场景");
            System.out.println("");
            return false;
        }
        System.out.println("=== 智能场景列表 ===");
        StringBuilder sb = new StringBuilder();
        for (AutomationScene s : household.getAutoScenes()) {
            sb.append("ID:").append(s.getSceneld()).append("\n");
            sb.append("名称:").append(s.getName()).append("\n");
            sb.append("描述:").append(s.getDescription()).append("\n");
            sb.append("--------------------\n");
        }
        System.out.println(sb.toString());
        System.out.println("");
        return true;
    }

    /**
     * 计算并在控制台输出当前家庭在指定时间范围内的能耗总和。
     *
     * <p>方法将遍历 household 中的设备，对于实现了 EnergyReporting 接口的设备（例如空调、灯泡）
     * 调用其 getReport(startTime, endTime) 方法累加能耗值。
     *
     * @param startTime 报告开始时间（包含）
     * @param endTime 报告结束时间（包含）
     * @throws IllegalArgumentException 如果 household 为 null
     */
    public String displayEnergyReportings(Date startTime, Date endTime) {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        if (household == null) throw new IllegalArgumentException("household not found");
        if (startTime.after(endTime)) {
            System.out.println("开始时间不能晚于结束时间");
            return null;
        }
        System.out.println("=== 能耗报告 ===");
        System.out.println("时间范围: " + dateFormat.format(startTime) + " 至 " + dateFormat.format(endTime));
        System.out.println(" ");
        double totalEnergy = 0.0;
        StringBuilder sb = new StringBuilder();
        for(Room r : household.getRooms()) {
            sb.append("房间: ").append(r.getName()).append("\n");
            for (Device d : r.getDevices()) {
                if(d instanceof AirConditioner || d instanceof LightBulb){
                    totalEnergy += ((EnergyReporting) d).getReport(startTime, endTime);
                    sb.append("  设备: ").append(d.getDeviceName()).append(" - ");
                    sb.append(((EnergyReporting) d).getReport(startTime, endTime)).append(" kWh").append("\n");
                }
            }
        }
        sb.append("总能耗: " + totalEnergy + " kWh");
        sb.append("\n");
        System.out.println(sb.toString());
        return sb.toString();
    }

    /**
     * 根据场景 ID 手动触发家庭中的自动化场景。
     *
     * <p>如果 household 为 null 或未找到对应的场景，会在控制台输出提示信息并返回。
     *
     * @param sceneId 要触发的自动化场景 ID
     */
    public void manualTrigSceneById(int sceneId) throws Exception {
        try {
            if (household == null) {
                System.out.println("Household not found");
                return;
            }
            AutomationScene s = household.findAutoSceneById(sceneId);
            if (s == null) {
                System.out.println("Scene not found");
                return;
            }
            s.manualTrig();
        }catch (Exception e) {
            throw e;
        }
    }
}
