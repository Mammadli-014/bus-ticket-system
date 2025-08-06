package model.entity;

import model.Entity;

import java.io.Serializable;
import java.util.List;

public class Seat extends Entity implements Serializable {
    private int koltukNo;
    private List<SeatReservation> reservations;

    public Seat(int koltukNo) {
        super(koltukNo);
    }

    public int getKoltukNo() {
        return koltukNo;
    }

    public List<SeatReservation> getRezervasyonlar() {
        return reservations;
    }

    public void addRezervasyon(SeatReservation rezervasyon) {
        reservations.add(rezervasyon);
    }
}
