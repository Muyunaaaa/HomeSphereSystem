package service;

import model.*;

import java.util.zip.CheckedOutputStream;

public class DeviceManagerService {
    public DeviceManagerService() {}
    public boolean addDevice(Device device,Room room) {
        if(room == null) return false;
        return room.addDevice(device);
    }

    public boolean removeDevice(Device device,Room room) {
        return room.removeDevice(device.getDeviceId());
    }

    public boolean listAllDevices(HomeSphereSystem homeSphereSystem) {
        return homeSphereSystem.displayDevices();
    }

    public boolean removeDeviceById(HomeSphereSystem homeSphereSystem, int deviceId) {
        for (Room room : homeSphereSystem.getHousehold().getRooms()) {
            Device device = room.findDeviceById(deviceId);
            if (device != null) {
                return room.removeDevice(deviceId);
            }
        }
        return false;
    }
}
