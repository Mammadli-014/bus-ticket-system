package service.userServicesInter;

import model.entity.Route;
import model.entity.Stop;
import model.entity.Ticket;
import model.entity.User;

public interface TicketServiceInter {
    Ticket buyTicket(User user, Route route, int seat, Stop boardingStop, Stop destinationStop);
    void cancelTicket(Ticket ticket);
}
