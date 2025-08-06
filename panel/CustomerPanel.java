package panel;

import menu.menuService.LogOutService;
import model.entity.User;
import panel.common.UserPanel;
import service.userService.RouteService;
import service.userService.UserService;
import service.userServicesInter.UserServiceInter;
import util.ActiveUserManager;

import java.sql.SQLOutput;
import java.util.Scanner;

public class CustomerPanel extends UserPanel {
    Scanner scanner=new Scanner(System.in);
    {System.out.println("Welcome to Customer panel");}

    public void showMenu(){
        LOOP: while(true){
                System.out.println("1-Write all Routes \n2-Tickets services \n3-Change Password\n4-Loged Out");
                int respond = scanner.nextInt();
            switch (respond) {
                case 1 -> RouteService.getInstance().listAllRoutes();
                case 2 -> System.out.println();
                case 3 -> UserService.getInstance().changePassword();
                case 4 -> {
                    LogOutService logOutService = new LogOutService();
                    logOutService.process();
                    break LOOP;
                }
            }
        }
    }


    private void tickecService(){
        System.out.println("What service do you want to use?");
        System.out.println("1-Buy new Ticket\n2-Return Ticket");
        int respond =scanner.nextInt();
        switch (respond){
            case 1 -> System.out.println("   ");
            case 2 -> System.out.println("   ");
        }

    }
}
