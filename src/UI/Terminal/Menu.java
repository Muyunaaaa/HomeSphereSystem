package UI.Terminal;

import model.HomeSphereSystem;

import java.util.Scanner;

public abstract class Menu {
    protected Menu nextMenu;
    protected Scanner scanner = new Scanner(System.in);
    public Menu getNextMenu() {
        return nextMenu;
    }
    public abstract void display();
    public abstract void select(HomeSphereSystem homeSphereSystem,String option) throws Exception;
}
