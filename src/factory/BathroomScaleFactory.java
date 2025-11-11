package factory;

import model.BathroomScale;
import model.Device;
import model.Manufacturer;

public class BathroomScaleFactory implements DeviceFactory{
    @Override
    public Device createDevice(int DeviceId, String name, Manufacturer manufacturer) {
        return new BathroomScale(DeviceId, name, manufacturer);
    }
}
