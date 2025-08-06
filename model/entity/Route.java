package model.entity;

import model.Entity;
import util.ActiveUserManager;
import util.Config;
import util.Tools;

import java.io.Serializable;

public class Route extends Entity implements Serializable {
    private Stop[] stopsInRoute;
    private Bus bus;
    private int pricePerStop;
    private int minutesPerStops;

    public Route(Stop[] stopsInRoute, Bus bus, int pricePerStop, int minutesPerStops) {
        super(Tools.getInstance().idGenerator("ROUTE"));
        this.stopsInRoute = stopsInRoute;
        this.bus = bus;
        this.pricePerStop = pricePerStop;
        this.minutesPerStops = minutesPerStops;
        Config.getInstance().addRoute(this);
    }

    public int getRouteId() {
        return id;
    }

    public Stop[] getStops() {
        return stopsInRoute;
    }

    private void setStops(Stop[] stops) {
        this.stopsInRoute = stops;
    }

    public Bus getBus() {
        return bus;
    }

    public void setBus(Bus bus) {
        this.bus = (ActiveUserManager.isAdmin()) ? bus : this.bus;
    }

    public void setPricePerStop(int pricePerStop) {
        this.pricePerStop = (ActiveUserManager.isAdmin()) ? pricePerStop : this.pricePerStop;
    }

    public int getPricePerStop() {
        return pricePerStop;
    }

    public void setMinutesPerStops(int minutesPerStops) {
        this.minutesPerStops = (ActiveUserManager.isAdmin()) ? minutesPerStops : this.minutesPerStops;
    }

    public int getMinutesPerStops() {
        return minutesPerStops;
    }

    public void extendRoute(Stop stop, int locationInRoute) {
        if (ActiveUserManager.isAdmin()) {
            Stop[] temporaryStops = getStops();
            Stop[] newStops = new Stop[temporaryStops.length + 1];
            System.arraycopy(temporaryStops, 0, newStops, 0, locationInRoute);
            newStops[locationInRoute] = stop;
            System.arraycopy(temporaryStops, locationInRoute, newStops, locationInRoute + 1, temporaryStops.length - locationInRoute);
            setStops(newStops);
            Config.getInstance().refresh();
        }
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Route id:").append(id);
        stringBuilder.append("From:").append(getStops()[0]).append(" to ").append(getStops()[getStops().length - 1]);
        stringBuilder.append("Bus:").append(bus.toString());
        return stringBuilder.toString();
    }
}
