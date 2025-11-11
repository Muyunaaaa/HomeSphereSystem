package UI.Terminal;

import model.*;
import service.FileService;

import java.util.Scanner;
import java.util.Stack;

public class CommandUI {
    private Scanner scanner = new Scanner(System.in);
    private Stack<Menu> menuStack = new Stack<>();

    public CommandUI() {}

    public void Start(){
        FileService fileService = new FileService("src/data/household.dat");
        /*
         * 初始化系统单例
         */
        fileService.loadAllObjects();

        menuStack.add(new LogMenu());

        // Main loop
        /*
            主循环开始有一个进入对应菜单的函数，该函数从栈顶传入菜单实例，内部会生成对应的Service实例
            该函数执行对应的display展示初始菜单，接受用户输入后，通过select函数处理用户输入
            select函数处理完用户输入后，会将下一个菜单实例通过getNextMenu函数返回
            主循环将栈顶菜单弹出，并将下一个菜单实例压入栈中，进入下一轮循环
         */

        while(!menuStack.empty()) {
            try {
                Menu currentMenu = menuStack.peek();
                if (currentMenu == null) break;
                currentMenu.display();
                String input = scanner.nextLine();
                currentMenu.select(HomeSphereSystem.getInstance(), input);
                menuStack.pop();
                menuStack.push(currentMenu.getNextMenu());
            } catch (Exception e) {
                System.out.println(e.getMessage());
                e.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        CommandUI commandUI = new CommandUI();
        commandUI.Start();
    }
}
