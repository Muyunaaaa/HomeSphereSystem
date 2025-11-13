package model;

import java.util.ArrayList;
import java.util.List;

/**
 * 自动化场景类，表示智能家居的自动化场景
 * 包含场景名称、描述、动作列表和触发器列表
 *
 * @author 冯于洋
 * @version 1.0
 */
public class AutomationScene {
    /** 场景唯一标识符 */
    private int sceneId;
    /** 场景名称 */
    private String name;
    /** 场景描述 */
    private String description;
    /** 设备动作列表 */
    private List<DeviceAction> actions;

    /**
     * 默认构造函数，初始化场景基本属性
     */
    public AutomationScene() {
        this.actions = new ArrayList<>();
    }

    /**
     * 带参数的构造函数
     * @param name 场景名称
     * @param description 场景描述
     */
    public AutomationScene(int sceneId, String name, String description) {
        this();
        this.sceneId = sceneId;
        this.name = name;
        this.description = description;
    }

    /**
     * 获取场景ID
     * @return 场景唯一标识符
     */
    public int getSceneld() { return sceneId; }
    
    /**
     * 获取场景名称
     * @return 场景名称
     */
    public String getName() { return name; }
    
    /**
     * 获取场景描述
     * @return 场景描述
     */
    public String getDescription() { return description; }
    
    /**
     * 获取设备动作列表
     * @return 动作列表
     */
    public List<DeviceAction> getActions() { return actions; }

    /**
     * 添加设备动作
     * @param action 要添加的动作
     */
    public void addAction(DeviceAction action) {
        if (action != null) actions.add(action);
    }

    /**
     * 移除设备动作
     * @param action 要移除的动作
     */
    public void removeAction(DeviceAction action) { actions.remove(action); }

    public void setActions(List<DeviceAction> actions) { this.actions = actions; }
    public void setSceneId(int sceneId) { this.sceneId = sceneId; }
    public void setName(String name) { this.name = name; }
    public void setDescription(String description) { this.description = description; }

    /**
     * 手动触发场景
     */
    public void manualTrig() throws Exception{
        try {
            for (DeviceAction a : actions) {
                System.out.println("Manual triggering action: " + a);
                a.execute();
            }
        }catch (Exception e) {
            throw e;
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        AutomationScene scene = (AutomationScene) o;
        return sceneId == scene.sceneId;
    }

    @Override
    public String toString() {
        StringBuilder str = new StringBuilder();
        str.append("AutomationScene{sceneId=").append(sceneId)
           .append(", name='").append(name).append('\'')
           .append(", description='").append(description).append('\'')
           .append(", actions=[");
        for (DeviceAction action : actions) {
            str.append(action.toString()).append(", ");
        }
        str.append("]}");
        return str.toString();
    }
}
