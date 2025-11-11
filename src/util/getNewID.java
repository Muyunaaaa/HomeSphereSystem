package util;

import model.*;

public class getNewID {

    public static int getNewID(HomeSphereSystem homeSphereSystem, Class<?> clazz) {
        Household household = homeSphereSystem.getHousehold();
        int newId = 1;

        if (User.class.isAssignableFrom(clazz)) {
            for (User user : household.getUsers()) {
                if (user.getUserId() >= newId) {
                    newId = user.getUserId() + 1;
                }
            }
            return newId;

        } else if (Room.class.isAssignableFrom(clazz)) {
            for (Room room : household.getRooms()) {
                if (room.getRoomId() >= newId) {
                    newId = room.getRoomId() + 1;
                }
            }
            return newId;

        } else if (Device.class.isAssignableFrom(clazz)) {
            for (Room room : household.getRooms()) {
                for (Device device : room.getDevices()) {
                    if (device.getDeviceId() >= newId) {
                        newId = device.getDeviceId() + 1;
                    }
                }
            }
            return newId;
        }

        return -1; // 类型不支持
    }
}
