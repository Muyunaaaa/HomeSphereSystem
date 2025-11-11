package factory;

import model.Device;
import model.Manufacturer;

public interface DeviceFactory {
    Device createDevice(int DeviceId, String name, Manufacturer manufacturer);
}
