package IO;

import model.*;

import java.io.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * 将输入数据转换为.dat文件格式的类
 * 该类只负责与dat进行交互，不负责具体逻辑处理
 *
 * @author 冯于洋
 * @version 4.0
 */
public class InputToDat {
    private String filePath;

    public InputToDat(String filePath) {
        this.filePath = filePath;
    }

    //接受一个字符串数据和文件名，将数据保存为.dat文件
    public void saveObjToDatFile(Object obj) {
        try {
            // 1. 确保目录存在
            File file = new File(filePath);
            File parentDir = file.getParentFile();
            if (parentDir != null && !parentDir.exists()) {
                parentDir.mkdirs(); // 创建不存在的目录
            }

            // 2. 将对象转换为字符串
            String data = convertObjToString(obj);

            // 3. 写入文件（追加模式）
            try (BufferedWriter bw = new BufferedWriter(new FileWriter(file, true))) {
                bw.write(data);
                bw.newLine();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    //接受一个Object对象，将其转换为格式要求的字符串
    public String convertObjToString(Object obj) {
        if(obj == null) {
            throw new NullPointerException("Object is null");
        }

        if(obj instanceof Household ||
                obj instanceof Room ||
                obj instanceof User ||
                obj instanceof Manufacturer ||
                obj instanceof Device ||
                obj instanceof AutomationScene
        ) {return obj.toString();}
            throw new IllegalArgumentException("Unsupported object type for saving to .dat file");
    }
}
