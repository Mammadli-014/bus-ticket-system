package menu;

import menu.menuService.LogOutService;
import menu.menuService.LoginService;
import menu.menuService.SignupService;
import menu.menuServiceInter.IMenuService;

import java.util.Scanner;

public enum Menu {
    LOGIN("LOGIN", new LoginService()),
    SIGNUP("SIGNUP", new SignupService()),
    LOGOUT("LOGOUT", new LogOutService()),
    UNKNOWN(),
    ;
    private String message;
    private IMenuService IMenuService;

    public String getMessage() {
        return message;
    }

    Menu(String message, IMenuService IMenuService) {
        this.message = message;
        this.IMenuService = IMenuService;
    }

    Menu() {
    }


    public static Menu selectMenu() {
        System.out.print("Select number: ");
        Scanner s = new Scanner(System.in);
        try {
            int index = s.nextInt();
            switch (index) {
                case 1 : return LOGIN;
                case 2 : return SIGNUP;
                case 3 : {System.exit(0);}
            }
        } catch (Exception e) {
            System.out.println("Invalid input!");
            return UNKNOWN;
        }
        return null;
    }


    public void service() {
        IMenuService.process();
    }

    public static void showServices() {
        int i = 1;
        Menu[] m1 = Menu.values();
        for (Menu m : m1) {
            if (m == UNKNOWN) continue;
            if (!m.message.equals("LOGOUT")) System.out.println(i + " " + m.message);
            i++;
        }
        System.out.println("3 TERMINATE THE PROGRAM");
        System.out.println();
    }
}
