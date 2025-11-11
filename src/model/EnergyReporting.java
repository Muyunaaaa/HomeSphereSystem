package model;

import java.util.Date;

/**
 * 能耗报告接口，定义了设备能耗相关的方法
 * 实现此接口的设备可以提供能耗信息
 *
 * @author 冯于洋
 * @version 1.0
 */
public interface EnergyReporting {
    /**
     * 获取设备当前功率消耗
     * @return 功率值（千瓦）
     */
    double getPower();
    
    /**
     * 获取指定时间段的能耗报告
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 能耗值（千瓦时）
     */
    double getReport(Date startTime, Date endTime);
}
