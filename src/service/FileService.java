package service;

import IO.InputToDat;
import IO.OutputToDat;
import model.*;

import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class FileService {
    private String filePath;
    private InputToDat inputToDat;
    private OutputToDat outputToDat;

    // 构造函数，初始化文件服务
    public FileService(String filePath) {
        this.inputToDat = new InputToDat(filePath);
        this.outputToDat = new OutputToDat(filePath);
    }

    //将文件中的所有对象按照依赖关系顺序加载到内存中
    public void loadAllObjects() {
        try {
            var dataLines = outputToDat.readDatFile();

            // 分类存储每一行
            Map<String, List<String>> categorizedData = new HashMap<>();
            for (String line : dataLines) {
                Pattern classNamePattern = Pattern.compile("^([A-Za-z_][A-Za-z0-9_]*)\\{");
                Matcher matcher = classNamePattern.matcher(line);
                if (matcher.find()) {
                    String className = matcher.group(1);
                    categorizedData.computeIfAbsent(className, k -> new ArrayList<>()).add(line);
                }
            }

            // 定义加载顺序
            String[] creationOrder = {
                    "Household",
                    "Room",
                    "User",
                    "Manufacturer",
                    "AirConditioner", "BathroomScale", "LightBulb", "SmartLock",
                    "AutomationScene"
            };

            // 按顺序加载
            for (String className : creationOrder) {
                List<String> lines = categorizedData.get(className);
                if (lines == null) continue;

                for (String line : lines) {
                    Object obj = outputToDat.convertDatToObject(line);

                    if (obj instanceof Household) {
                        HomeSphereSystem.getInstance().setHousehold((Household) obj);
                    } else if (obj instanceof Room) {
                        HomeSphereSystem.getInstance().getHousehold().addRoom((Room) obj);
                    } else if (obj instanceof User) {
                        HomeSphereSystem.getInstance().getHousehold().addUser((User) obj);
                    } else if (obj instanceof AutomationScene) {
                        HomeSphereSystem.getInstance().getHousehold().addAutoScene((AutomationScene) obj);
                    } else if (obj instanceof Manufacturer) {
                        HomeSphereSystem.getInstance().addManufacturer((Manufacturer) obj);
                    }

                    System.out.println("Loaded: " + obj);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    //将对象写入
    public void writeObjectToFile(Object obj, String filePath) {
        inputToDat.saveObjToDatFile(obj);
    }

    //将对象删除
    //将对象修改

    //查找对象
    public Object getObjectFromFile(Class<?> clazz,int id) {
        try {
            var dataLines = outputToDat.readDatFile();
            for (String line : dataLines) {
                Pattern classNamePattern = Pattern.compile("^([A-Za-z_][A-Za-z0-9_]*)\\{");
                Matcher classNameMatcher = classNamePattern.matcher(line);
                if (!classNameMatcher.find()) {
                    throw new IllegalArgumentException("Data format is incorrect, cannot find class name");
                }
                String className = classNameMatcher.group(1);
                if(!clazz.isAssignableFrom(Class.forName("model." + className))) {continue;}

                //找到了对应的类名，继续找id
                Pattern fieldPattern = Pattern.compile("([A-Za-z_][A-Za-z0-9_]*)=([^,}\\]]+)");
                Matcher fieldMatcher = fieldPattern.matcher(line);
                fieldMatcher.find();
                int fieldId = Integer.parseInt(fieldMatcher.group(2).trim());
                    if (fieldId == id) {
                        return outputToDat.convertDatToObject(line);
                    }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
