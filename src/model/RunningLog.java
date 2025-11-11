package model;

import com.alibaba.fastjson2.annotation.JSONField;

import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * 运行日志类，记录设备的运行日志信息
 * 包含日志ID、时间、事件、类型和备注信息
 *
 * @author 冯于洋
 * @version 1.0
 */
public class RunningLog {
    /** 日志时间 */
    private Date dateTime;
    /** 事件描述 */
    private String event;
    /** 日志类型 */
    private Type type;
    /** 备注信息 */
    private String note;

    /**
     * 构造函数
     * @param dateTime 日志时间
     * @param event 事件描述
     * @param type 日志类型
     * @param note 备注信息
     */
    public RunningLog(Date dateTime, String event, Type type, String note) {
        this.dateTime = dateTime;
        this.event = event;
        this.type = type;
        this.note = note;
    }

    public enum Type {
        INFO(1),
        WARNING(2),
        ERROR(3);

        private final int value;

        Type(int value) {
            this.value = value;
        }

        public int getValue() {
            return value;
        }

        public String toString() {
            switch (this) {
                case INFO:
                    return "INFO";
                case WARNING:
                    return "WARNING";
                case ERROR:
                    return "ERROR";
                default:
                    return "UNKNOWN";
            }
        }
    }
    
    /**
     * 获取日志时间
     * @return 日志时间
     */
    public Date getDateTime() { return dateTime; }
    
    /**
     * 获取事件描述
     * @return 事件描述
     */
    public String getEvent() { return event; }
    
    /**
     * 获取日志类型
     * @return 日志类型
     */
    public Type getType() { return type; }
    
    /**
     * 获取备注信息
     * @return 备注信息
     */
    public String getNote() { return note; }

    @JSONField(serialize = false)
    public String getFormattedDateTime() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        return sdf.format(dateTime);
    }

    @Override
    public String toString() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        return "RunningLog{dateTime='" + sdf.format(dateTime) + ", event='" + event  + "', type=" + type  + ", note=" + note + "}";
    }
}
