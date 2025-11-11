package test;

import IO.InputToDat;
import IO.OutputToDat;
import model.*;
import service.FileService;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class ioTest {
    private static InputToDat inputToDat = new InputToDat("src/data/household.dat");
    private static OutputToDat outputToDat = new OutputToDat("src/data/household.dat");
    public static void main(String[] args) {
        //testInput();
        //testOutput();
        testLoader();
    }

    public static void testOutput(){
        try {
            List<String> data = outputToDat.readDatFile();
            for(String line : data){
                Object target = outputToDat.convertDatToObject(line);
                System.out.println(target.toString());
            }
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    public static void testInput(){
        try {
            Manufacturer airConditionerManufacturer = new Manufacturer(1, "AirConditionerManufacturer", "ZIGBEE, WIFI");

            Room livingRoom = new Room(1, "客厅", 60);

            Device airConditioner = new AirConditioner(1205, "客厅空调", airConditionerManufacturer);

            Device masterAC = new AirConditioner(2929, "主卧空调", airConditionerManufacturer);

            String filePath = "src/data/testOutput.dat";

            List<Object> objectsToSave = new ArrayList<>();
            objectsToSave.add(airConditionerManufacturer);
            objectsToSave.add(livingRoom);
            objectsToSave.add(airConditioner);
            objectsToSave.add(masterAC);
            for (Object obj : objectsToSave) {
                inputToDat.saveDatFile(obj);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void testLoader(){
        FileService fileService = new FileService("src/data/household.dat");
        fileService.loadAllObjects();
    }
}
