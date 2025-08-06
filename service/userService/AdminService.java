package service.userService;

import model.entity.*;
import model.enums.*;
import service.userServicesInter.AdminServiceInter;
import util.Config;
import util.Tools;

import java.util.Scanner;

public class AdminService implements AdminServiceInter {
    private static AdminService instance = null;
    private static Scanner s = new Scanner(System.in);

    private AdminService() {
    }

    public static AdminService getInstance() {
        if (instance == null) {
            instance = new AdminService();
        }
        return instance;
    }

    @Override
    public void enterStopInRoute() {
        Stop stop;
        while (true) {
            System.out.println("Is it a new Stop? + -");
            String respond = s.nextLine();
            if ("+".equals(respond)) {
                stop = createStop();
                break;
            } else if ("-".equals(respond)) {
                stop = StopService.getInstance().findStop();
                break;
            } else {
                System.out.println("Invalid input , try again \n");
            }
        }

        Route[] routes = Config.getInstance().getRoutes();
        for (Route r : routes) System.out.println(r);

        System.out.println("Which route do you want to extend?");
        int routeId = s.nextInt();
        System.out.println("Which number do you want to add the Stop?");
        int locationInRoute = s.nextInt();
        Route route = ((Route) Tools.getInstance().binarySearch(routeId, Config.getInstance().getRoutes()));
        route.extendRoute(stop, locationInRoute);

        System.out.println("Route has succesfully extended!");
    }

    @Override
    public Stop createStop() {
        System.out.println("Enter Stop's name ");
        s.next();
        String name = s.nextLine();
        Stop a;
        while (true) {
            System.out.println("Enter Stop's no:");
            int num = s.nextInt();
            if (Tools.getInstance().isUnique("STOP", num)) {
                 a=new Stop(name,num);
                 Config.getInstance().refresh();
                 return a;
            }else System.out.println("This num is not unique , try again");
        }
    }

    @Override
    public void createBus() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Bus number plate");
        String plate = scanner.nextLine();

        System.out.println("Enter Bus seat numbers?");
        int seatNums = scanner.nextInt();

        Bus bus = new Bus(comfortRequest(), plate, seatRequest(), seatNums);

    }

    @Override
    public void createRoute() {

    }

    @Override
    public void listAllBuses() {
        Bus[] buses = Config.getInstance().getBuses();
        for (Bus bus : buses) {
            System.out.println(bus.toString());
            System.out.println();
        }
    }

    private SeatDesign seatRequest() {
        Scanner scanner = new Scanner(System.in);
        for (SeatDesign s : SeatDesign.values())
            System.out.println(s.toString());
        while (true) {
            System.out.println("Enter Bus seat design");
            String seatDesign = scanner.nextLine();
            for (SeatDesign s : SeatDesign.values())
                if (s.toString().equals(seatDesign))
                    return s;
        }
    }

    private Comfort comfortRequest() {
        Scanner scanner = new Scanner(System.in);
        for (Comfort s : Comfort.values())
            System.out.println(s.toString());
        while (true) {
            System.out.println("Enter Bus comfort design");
            String comfort = scanner.nextLine();
            for (Comfort s : Comfort.values())
                if (s.toString().equals(comfort))
                    return s;
        }
    }

}
