package test;

import Formatter.HtmlRunningLogFormatter;

public class htmlTest {
    public static void main(String[] args) {
        try {
            HtmlRunningLogFormatter formatter = new HtmlRunningLogFormatter();
            System.out.print(formatter.format(fastJsonTest.createHousehold()));
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
