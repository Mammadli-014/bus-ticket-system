package service.userServicesInter;

import model.entity.Stop;

public interface SeatServiceInter {
    void reserveSeat();
    void releaseSeat(int num,Stop boardingStop, Stop destinationStop);
    //void releaseSeat(Seat seat, Stop boardingStop, Stop destinationStop);
    void listAllAvaiableSeats();

}
