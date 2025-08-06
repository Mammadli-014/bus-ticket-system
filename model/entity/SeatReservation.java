package model.entity;

public class SeatReservation {
    private Stop indigiDurak;
    private Stop bindigiDurak;

    public SeatReservation(Stop indigiDurak, Stop bindigiDurak) {
        this.indigiDurak = indigiDurak;
        this.bindigiDurak = bindigiDurak;
    }

    public Stop getIndigiDurak() {
        return indigiDurak;
    }

    public Stop getBindigiDurak() {
        return bindigiDurak;
    }


}
