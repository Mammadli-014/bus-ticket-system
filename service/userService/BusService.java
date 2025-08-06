package service.userService;

import model.entity.Bus;
import service.userServicesInter.BusServiceInter;
import util.Config;
import util.Tools;

import java.util.Scanner;

public class BusService implements BusServiceInter {
    private static Scanner scanner = new Scanner(System.in);
    private static BusService busService = null;

    private BusService() {
    }

    public static BusService getInstance() {
        if (busService == null) {
            busService = new BusService();
        }
        return busService;
    }

    public Bus findBus() {
        Bus[] buses = Config.getInstance().getBuses();
        for (Bus b : buses) {
            System.out.println(b);
            System.out.println();
        }
        System.out.println("Write bus's id");
        int respond = scanner.nextInt();
        return findBusByID(respond);
    }


    @Override
    public Bus findBusByID(int id) {
        return (Bus) Tools.getInstance().binarySearch(id, Config.getInstance().getBuses());
    }
}
