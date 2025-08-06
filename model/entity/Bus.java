package model.entity;

import model.Entity;
import model.enums.Comfort;
import model.enums.SeatDesign;
import util.Config;
import util.Tools;

import java.io.Serializable;
import java.util.List;

public class Bus extends Entity implements Serializable {
    private final Comfort comfort;
    private final SeatDesign seatDesign;
    private final int seatNums;
    private List<Seat> seats;
    private String numberPlate;

    public Bus(Comfort comfort, String numberPlate,SeatDesign seatDesign,int seatNums) {
        super(Tools.getInstance().idGenerator("BUS"));
        this.comfort = comfort;
        this.numberPlate = numberPlate;
        this.seatDesign=seatDesign;
        this.seatNums=seatNums;
        complateBusSeats();
        Config.getInstance().addBus(this);
    }

    public int getId() {
        return id;
    }

    public Comfort getComfort() {
        return comfort;
    }

    public SeatDesign getSeatDesign() {
        return seatDesign;
    }

    public String getNumberPlate() {
        return numberPlate;
    }

    private void complateBusSeats(){
        for (int i = 1; i < seatNums+1; i++) {
            seats.add(new Seat(i));
        }
    }

    public String toString() {
    StringBuilder message=new StringBuilder();
    message.append("Bus Detail:");
    message.append("Bus number plate:").append(numberPlate).append("\n");
    message.append("Comfort:").append(comfort);
    message.append("Seat design:").append(seatDesign);
    return message.toString();
    }

}