package model;

import java.util.ArrayList;
import java.util.List;

/**
 * 用户类，表示智能家居系统的用户
 * 包含用户的基本信息和成员关系
 *
 * @author 冯于洋
 * @version 1.0
 */
public class User {
    /** 用户唯一标识符 */
    private int userId;
    /** 登录用户名 */
    private String loginName;
    /** 登录密码 */
    private String loginPassword;
    /** 用户真实姓名 */
    private String userName;
    /** 用户邮箱 */
    private String email;
    /** 是否为管理员 */
    private boolean isAdmin;

    /**
     * 默认构造函数，初始化用户基本属性
     */
    public User() {}

    /**
     * 带参数的构造函数
     * @param id 用户ID（已弃用，使用UUID）
     * @param loginName 登录用户名
     * @param loginPassword 登录密码
     * @param userName 用户真实姓名
     * @param email 用户邮箱
     */
    public User(int id,String loginName, String loginPassword, String userName, String email) {
        this();
        this.userId = id;
        this.loginName = loginName;
        this.loginPassword = loginPassword;
        this.userName = userName;
        this.email = email;
        this.isAdmin= false;
    }

    public User(int id,String loginName, String loginPassword, String email , boolean isAdmin) {
        this();
        this.userId = id;
        this.loginName = loginName;
        this.loginPassword = loginPassword;
        this.userName = "未命名用户";
        this.email = email;
        this.isAdmin= isAdmin;
    }
    /**
     * 获取用户ID
     * @return 用户唯一标识符
     */
    public int getUserId() { return userId; }
    
    /**
     * 获取登录用户名
     * @return 登录用户名
     */
    public String getLoginName() { return loginName; }
    
    /**
     * 获取登录密码
     * @return 登录密码
     */
    public String getLoginPassword() { return loginPassword; }
    
    /**
     * 获取用户真实姓名
     * @return 用户真实姓名
     */
    public String getUserName() { return userName; }
    
    /**
     * 获取用户邮箱
     * @return 用户邮箱
     */
    public String getemail() { return email; }
    
    /**
     * 获取用户成员是否为管理员
     * @return 是否为管理员
     */
    public boolean isAdmin() { return isAdmin; }

    public void toggleAdmin(){
        this.isAdmin = !isAdmin;
    }
    /**
     * 设置登录用户名
     * @param loginName 登录用户名
     */
    public void setLoginName(String loginName) { this.loginName = loginName; }
    
    /**
     * 设置登录密码
     * @param loginPassword 登录密码
     */
    public void setLoginPassword(String loginPassword) { this.loginPassword = loginPassword; }
    
    /**
     * 设置用户真实姓名
     * @param userName 用户真实姓名
     */
    public void setUserName(String userName) { this.userName = userName; }
    
    /**
     * 设置用户手机号码
     * @param email 用户手机号码
     */
    public void setemail(String email) { this.email = email; }



    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        User user = (User) o;
        return userId == user.userId;
    }

    @Override
    public String toString() {
        return "User{userId=" + userId + ", loginName='" + loginName + "', userName='" + userName + "', email='" + email + "'" + ", isAdmin =" + isAdmin+ " }";
    }
}
