package factory;

import model.Device;
import model.LightBulb;
import model.Manufacturer;

public class LightBulbFactory implements DeviceFactory{
    @Override
    public Device createDevice(int DeviceId, String name, Manufacturer manufacturer) {
        return new LightBulb(DeviceId, name, manufacturer);
    }
}
