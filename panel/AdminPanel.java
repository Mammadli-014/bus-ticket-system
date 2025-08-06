package panel;

import menu.menuService.LogOutService;
import panel.common.UserPanel;
import service.userService.*;

import java.util.Scanner;

public class AdminPanel extends UserPanel {
    private AdminService adminService=AdminService.getInstance();
    private BusService busService =BusService.getInstance();
    private RouteService routeService=RouteService.getInstance();
    private StopService stopService= StopService.getInstance();
    private static Scanner scanner = new Scanner(System.in);

    void welcome() {
        System.out.println("Welcome to Admin panel");
    }

    @Override
    public void showMenu() {
        welcome();
        LOOP:
        while (true) {
            System.out.println("Which service do you want?");
            System.out.println("1-Bus 2-Route 3-Stop 4-Ticket 5-LogOut");
            int secim = scanner.nextInt();
            switch (secim) {
                case 1 -> bus();
                case 2 -> route();
                case 3 -> stop();
                case 4 -> ticket();
                case 5 -> {
                LogOutService s=new LogOutService();
                s.process();
                break LOOP;
                }
            }
        }
    }

    private void bus() {
        LOOP:
        while (true) {
            System.out.println("Which service do you want?");
            System.out.println("1-search Bus?\n2-Create new Bus\n3- List all Buses\n4-exit");
            int respond = scanner.nextInt();
            switch (respond) {
                case 1 -> busService.findBus();
                case 2 -> adminService.createBus();
                case 3 -> adminService.listAllBuses();
                case 4 -> {
                    break LOOP;
                }
            }
        }
    }

    private void route() {
        LOOP:
        while (true) {
            System.out.println("Which service do you want?");
            System.out.println("1-Create new Route\n2-Enter a stop in a Route\n3-List all Routes\n4-Change Route id");
            System.out.print("5-Change Route's price per stop\n6-Change Route's duration per stop\n7-Exit");
            int respond = scanner.nextInt();
            switch (respond) {
                case 1 -> adminService.createRoute();
                case 2 -> adminService.enterStopInRoute();
                case 3 -> routeService.listAllRoutes();
                case 4 -> routeService.setRouteId(RouteService.getInstance().findRoute());
                case 5 -> routeService.setPricePerStop(routeService.findRoute());
                case 6 -> routeService.setMinutesPerStop(routeService.findRoute());
                case 7 -> {
                    break LOOP;
                }
            }
        }
    }

    private void stop() {
        LOOP:while (true) {
            System.out.println("Which service do you want?");
            System.out.println("1-Create new Stop\n2- List all Stops\n3- Set Stop's name\n4- Set Stop's ID\n5-Exit");
            int respond = scanner.nextInt();
            switch (respond) {
                case 1 -> adminService.createStop();
                case 2 -> stopService.listAllStops();
                case 3 -> stopService.setStopName(stopService.findStop());
                case 4 -> stopService.setStopID(stopService.findStop());
                case 5 -> {
                    break LOOP;
                }
            }
        }
    }

    private void ticket() {

    }
}