package service.userService;

import model.entity.Route;
import model.entity.Stop;
import model.entity.Ticket;
import model.entity.User;
import service.userServicesInter.TicketServiceInter;
import util.Config;

import java.util.Scanner;

public class TicketService implements TicketServiceInter {
    @Override
    public Ticket buyTicket(User user, Route route, int seat, Stop boardingStop, Stop destinationStop) {
        return null;
    }

    @Override
    public void cancelTicket(Ticket ticket) {

    }

    private void buyticket(){
        Scanner scanner=new Scanner(System.in);
        Route[] route = Config.getInstance().getRoutes();

        System.out.println("Where do you want to get in and descned ? enter with a space");
        String respond=scanner.nextLine();
        String getInLocation=respond.split(" ")[0];
        String descendLocation=respond.split(" ")[1];

        System.out.println("Avaiable routes:");
        for (Route value : route) {
            Stop[] stops = value.getStops();
            boolean first = false, second = false; int stopNumFirst=0,stopNumSecond = 0;
            for (int i=0;i<stops.length;i++) {
                if (getInLocation.equals(stops[i].toString())) {
                    stopNumFirst=i;
                    first = true;
                } else if (descendLocation.equals(stops[i].toString())) {
                    stopNumSecond=i;
                    second = true;
                }
            }
            if (first && second) {
                System.out.println(value);
                System.out.println("Price for this trip is "+Math.abs(stopNumSecond-stopNumFirst));
                System.out.println();
            }
        }


    }

}
