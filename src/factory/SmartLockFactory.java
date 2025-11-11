package factory;

import model.Device;
import model.Manufacturer;
import model.SmartLock;

public class SmartLockFactory implements DeviceFactory{
    @Override
    public Device createDevice(int DeviceId, String name, Manufacturer manufacturer) {
        return new SmartLock(DeviceId, name, manufacturer);
    }
}
