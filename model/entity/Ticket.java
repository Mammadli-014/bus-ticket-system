package model.entity;

import java.io.Serializable;

public class Ticket implements Serializable {
    private final String ticketNumber;
    private User user;
    private final int seatNo;


    public Ticket(String ticketNumber, User user, int seatNo) {
        this.ticketNumber = ticketNumber;
        this.user = user;
        this.seatNo = seatNo;
    }

    public String getTicketNumber() {
        return ticketNumber;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public int getSeatNo() {
        return seatNo;
    }
}
