package service.userService;

import model.entity.Route;
import service.userServicesInter.RouteServiceInter;
import util.Config;
import util.Tools;

import java.util.Scanner;

public class RouteService implements RouteServiceInter {
    private static RouteService instance = null;
    private static Scanner scanner = new Scanner(System.in);
    private RouteService() {
    }

    public static RouteService getInstance() {
        if (instance == null) {
            instance = new RouteService();
        }
        return instance;
    }

    public void setRouteId(Route route) {
        while (true) {
            System.out.println("Enter id that you want");
            Scanner scanner = new Scanner(System.in);
            int respond = scanner.nextInt();
            if (Tools.getInstance().isUnique("ROUTE", respond)) {
                route.setID(respond);
                break;
            } else System.out.println("This is is using");
        }
    }

    @Override
    public Route findRouteByID(int id) {
        return (Route) Tools.getInstance().binarySearch(id, Config.getInstance().getRoutes());
    }

    public Route findRoute() {
        Scanner s = new Scanner(System.in);
        Route[] routes = Config.getInstance().getRoutes();
        for (Route r : routes) {
            System.out.println(r);
        }
        System.out.println("Enter id here");
        return findRouteByID(s.nextInt());
    }

    @Override
    public void setMinutesPerStop(Route route) {
        System.out.println("Enter a num :");
        int num=scanner.nextInt();
        route.setMinutesPerStops(num);
    }


    @Override
    public void setPricePerStop(Route route) {
        System.out.println("Enter a num :");
        int num=scanner.nextInt();
        route.setPricePerStop(num);
    }

    public void listAllRoutes() {
        Route[] routes = Config.getInstance().getRoutes();
        if (routes != null)
            for (Route route : routes) {
            System.out.println(route.toString());
            System.out.println();
        }
        else System.out.println("There is no avaiable route");
    }

}
