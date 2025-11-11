package factory;

import model.AirConditioner;
import model.Device;
import model.Manufacturer;

public class AirConditionerFactory implements DeviceFactory{
    @Override
    public Device createDevice(int DeviceId, String name, Manufacturer manufacturer) {
        return new AirConditioner(DeviceId, name, manufacturer);
    }
}
