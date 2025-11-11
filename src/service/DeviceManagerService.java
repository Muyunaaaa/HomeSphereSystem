package service;

import model.*;

import java.util.zip.CheckedOutputStream;

public class DeviceManagerService {
    public DeviceManagerService() {}
    public boolean addDevice(Device device,Room room) {
        return room.addDevice(device);
    }

    public boolean removeDevice(Device device,Room room) {
        return room.removeDevice(device.getDeviceId());
    }

    public boolean listAllDevices(HomeSphereSystem homeSphereSystem) {
        return homeSphereSystem.displayDevices();
    }
}
