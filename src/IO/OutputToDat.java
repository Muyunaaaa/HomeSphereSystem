package IO;

import exception.FileReaderException;
import model.*;
import service.FileService;
import util.GetFieldIncludingSuper;
import util.splitTopLevelCommas;

import java.io.BufferedReader;
import java.io.FileReader;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class OutputToDat {
    private String filePath;

    public OutputToDat(String filePath) {
        this.filePath = filePath;
    }

    public List<String> readDatFile() {
        List<String> data = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(
                new FileReader(filePath)
        )
        ) {
            String line;
            while ((line = br.readLine()) != null) {
                data.add(line);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return data;
    }

    /**
     * 将一行 dat 文本转换为对象
     */
    public Object convertDatToObject(String data) throws Exception {
        // 1. 获取类名
        Pattern classNamePattern = Pattern.compile("^([A-Za-z_][A-Za-z0-9_]*)\\{");
        Matcher classNameMatcher = classNamePattern.matcher(data);
        if (!classNameMatcher.find()) {
            throw new IllegalArgumentException("Data format is incorrect, cannot find class name");
        }
        String className = classNameMatcher.group(1);

        // 2. 根据类名获取 Class 对象
        Class<?> clazz;
        try {
            clazz = Class.forName("model." + className);
        } catch (ClassNotFoundException e) {
            throw new IllegalArgumentException("Class " + className + " does not exist");
        }

        // 3. 创建对象
        Object obj = clazz.getDeclaredConstructor().newInstance();//默认使用无参构造函数

        // 4. 匹配列表字段
        Pattern listPattern = Pattern.compile("([A-Za-z_][A-Za-z0-9_]*)=\\[(.*?)\\]");
        Matcher listMatcher = listPattern.matcher(data);
        while (listMatcher.find()) {
            String fieldName = listMatcher.group(1).trim();
            String valueStr = listMatcher.group(2).trim();

            Field field = GetFieldIncludingSuper.getFieldIncludingSuper(clazz, fieldName);

            // 拆分列表元素，保证顶层逗号才拆
            List<String> itemsStrs = splitTopLevelCommas.splitTopLevelCommas(valueStr);
            List<Object> items = new ArrayList<>();
            for (String itemStr : itemsStrs) {
                Object itemObj = convertDatToObject(itemStr);
                items.add(itemObj);
            }

            field.set(obj, items);
        }

        // 5. 匹配普通字段
        Pattern fieldPattern = Pattern.compile("([A-Za-z_][A-Za-z0-9_]*)=([^,}\\]]+)");
        Matcher fieldMatcher = fieldPattern.matcher(data);
        while (fieldMatcher.find()) {
            String fieldName = fieldMatcher.group(1).trim();
            String valueStr = fieldMatcher.group(2).trim();

            // 跳过已经处理过的列表字段
            if (clazz.getDeclaredFields() != null) {
                Field checkField;
                try {
                    checkField = GetFieldIncludingSuper.getFieldIncludingSuper(clazz, fieldName);
                    if (List.class.isAssignableFrom(checkField.getType())) continue;
                } catch (NoSuchFieldException ignored) {
                }
            }

            // 特殊字段处理
            if (clazz.getSimpleName().equals("Household") && fieldName.equals("adminId")) {
//                Field field = clazz.getDeclaredField("admin");
//                field.setAccessible(true);
//                Household household = HomeSphereSystem.getInstance().getHousehold();
//                User adminUser = household.findUserById(Integer.parseInt(valueStr));
//                if (adminUser != null) field.set(obj, 1);
                continue;
            }

            if (clazz.getSimpleName().equals("User")) {
                if (fieldName.equals("isAdmin")) {
                    // 如果是管理员，则设置Household的admin字段
                    if (Boolean.parseBoolean(valueStr)) {
                        Household household = HomeSphereSystem.getInstance().getHousehold();
                        if (household != null) {
                            household.setAdmin((User) obj);
                        } else {
                            throw new FileReaderException("Household未找到，请保证Household对象在User对象之前被加载");
                        }
                    }
                }
            }

            if (clazz.getSimpleName().equals("DeviceAction")) {
                if (fieldName.equals("deviceId")) {
                    Field field = GetFieldIncludingSuper.getFieldIncludingSuper(clazz, "device");
                    FileService fileService = new FileService(filePath);
//                    Device device = (Device) fileService.getObjectFromFile(Device.class, Integer.parseInt(valueStr));
                    //这里这么写也不科学，不应该直接读取内存中的对象，但为了保证数据一致性，只能这样做
                    //如果后续我们能够保证每次修改某个对象的属性时，都会同步更新文件中的数据，那么就可以避免这种不科学的做法
                    //但是题目要求我们从文件中加载对象，因此只能这样做
                    Device device = HomeSphereSystem.getInstance().getHousehold().findDeviceById(Integer.parseInt(valueStr));
                    if (device != null) {
                        field.set(obj, device);
                    } else {
                        throw new FileReaderException("Device未找到，请保证Device对象在DeviceAction对象之前被加载或文件中的Device ID正确");
                    }
                    continue;
                }
            }

            if (Device.class.isAssignableFrom(clazz)) {
                if (fieldName.equals("manufacturerId")) {
                    Field field = GetFieldIncludingSuper.getFieldIncludingSuper(clazz, "manufacturer");
                    FileService fileService = new FileService(filePath);
                    Manufacturer manufacturer = HomeSphereSystem.getInstance().findManufacturerById(Integer.parseInt(valueStr));
                    if (manufacturer != null) field.set(obj, manufacturer);
                    continue;
                } else if (fieldName.equals("name")) {
                    Field field = GetFieldIncludingSuper.getFieldIncludingSuper(clazz, "deviceName");
                    Class<?> type = field.getType();
                    if (type == String.class) {
                        if ((valueStr.startsWith("'") && valueStr.endsWith("'")) ||
                                (valueStr.startsWith("\"") && valueStr.endsWith("\""))) {
                            valueStr = valueStr.substring(1, valueStr.length() - 1);
                        }
                        field.set(obj, valueStr);
                    }
                    field.set(obj, valueStr);
                    continue;
                } else if (fieldName.equals("roomId")) {//自动将设备添加到对应房间
//                    FileService fileService = new FileService(filePath);
//                    这里的实例是从文件中新加载进来的，与我们之前返回的Room实例无关，因此无法绑定到系统中的房间，因此这样做是没有用的
//                    Room targetRoom = ((Room) fileService.getObjectFromFile(Room.class, Integer.parseInt(valueStr)));
//                    if (targetRoom != null) {
//                        targetRoom.addDevice((Device) obj);
//                    }
                    // 其实下面的做法是不合理的，不应该在具体读取对象时就修改系统状态，但为了保证数据一致性，只能这样做
                    // 前提是Household已经被加载，即文件中Household对象在Room和Device对象之前
                    Room targetRoom = HomeSphereSystem.getInstance().getHousehold().findRoomById(Integer.parseInt(valueStr));
                    if (targetRoom != null) {
                        targetRoom.addDevice((Device) obj);
                    } else {
                        throw new FileReaderException("Room未找到，请保证Room对象在Device对象之前被加载或文件中的Room ID正确");
                    }
                    continue;
                }
            }

            // 反射赋值基本类型或字符串
            try {
                Field field = GetFieldIncludingSuper.getFieldIncludingSuper(clazz, fieldName);
                Class<?> type = field.getType();

                if (type == int.class || type == Integer.class) {
                    field.set(obj, Integer.parseInt(valueStr));
                } else if (type == double.class || type == Double.class) {
                    field.set(obj, Double.parseDouble(valueStr));
                } else if (type == boolean.class || type == Boolean.class) {
                    field.set(obj, Boolean.parseBoolean(valueStr));
                } else if (type == String.class) {
                    // 去掉单引号或双引号
                    if ((valueStr.startsWith("'") && valueStr.endsWith("'")) ||
                            (valueStr.startsWith("\"") && valueStr.endsWith("\""))) {
                        valueStr = valueStr.substring(1, valueStr.length() - 1);
                    }
                    field.set(obj, valueStr);
                } else {
                    field.set(obj, null);
                }

            } catch (NoSuchFieldException e) {
                System.out.println("Warning: Field " + fieldName + " not found in class " + className);
            }
        }
        return obj;
    }
}
