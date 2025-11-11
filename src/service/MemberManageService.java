package service;

import model.*;


public class MemberManageService {
    public MemberManageService() {}
    public boolean addMember(HomeSphereSystem homeSphereSystem,User user) {
        if(user == null) {return false;}
        if(homeSphereSystem == null) {return false;}
        Household household = homeSphereSystem.getHousehold();
        if (household != null) {
            household.getUsers().add(user);
        }
        return true;
    }

    public boolean removeMember(HomeSphereSystem homeSphereSystem,User user) {
        if(user == null) {
            System.out.println("ID输入有误或对应ID的成员不存在");
            return false;
        }
        if(user.equals(homeSphereSystem.getHousehold().getAdmin())) {
            System.out.println("无法删除管理员");
            return false;
        }
        Household household = homeSphereSystem.getHousehold();
        if (household == null) {return false;}
        if (!household.getUsers().contains(user)) {return false;}
        household.getUsers().remove(user);
        return true;
    }

    public void listMembers(HomeSphereSystem homeSphereSystem) {
        homeSphereSystem.displayUsers();
    }
}
