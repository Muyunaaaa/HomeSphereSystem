package test;

import Formatter.JsonRunningLogFormatter;
import Formatter.XmlRunningLogFormatter;

public class xmlTest {
    public static void main(String[] args) {
        try{
            XmlRunningLogFormatter formatter = new XmlRunningLogFormatter();
            System.out.print(formatter.format(fastJsonTest.createHousehold()));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
