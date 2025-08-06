package service.userService;

import model.entity.Stop;
import service.userServicesInter.StopServiceInter;
import util.Config;
import util.Tools;

import java.util.Scanner;


public class StopService implements StopServiceInter {
    private static Scanner scanner =new Scanner(System.in);

    private static StopService s = null;

    private StopService() {
    }

    public static StopService getInstance() {
        if (s == null) s = new StopService();
        return s;
    }

    @Override
    public void setStopName(Stop stop, String name) {
        stop.setName(name);
    }

    public void setStopName(Stop stop) {
        System.out.println("Enter stop name that you want:");
        String respond =scanner.nextLine();
        setStopName(stop,respond);
    }

    @Override
    public void setStopID(Stop stop,int num) {
        if (Tools.getInstance().isUnique("STOP",num))stop.setStopNo(num);
        else setStopID(stop);
    }

    public void setStopID(Stop stop){
        System.out.println("Enter stop id that you want");
        int id=scanner.nextInt();
        setStopID(stop,id);
    }

    @Override
    public Stop findStopByID(int num) {
        return (Stop) Tools.getInstance().binarySearch(num,Config.getInstance().getStops());
    }

    @Override
    public void listAllStops() {
        for (Stop s:Config.getInstance().getStops())
            System.out.println(s);
    }

    public Stop findStop(){
        Stop[] array = Config.getInstance().getStops();
        for (Stop stop : array) {
            System.out.println(stop);
        }

        System.out.println("Enter stop id:");
        int respond= scanner.nextInt();
        return findStopByID(respond);
    }

}
