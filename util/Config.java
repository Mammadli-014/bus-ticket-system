package util;

import model.entity.Bus;
import model.entity.Route;
import model.entity.Stop;
import model.entity.User;

import java.io.IOException;
import java.io.Serializable;

public class Config implements Serializable {
    private User[] users;
    private Route[] routes;
    private Stop[] stops;
    private Bus[] buses;
    private static Config config = null;
    private static final String fileURL = "C:\\WorkSpace\\BusTicket\\Object.dat";

    static {
        try {
            readConfig();
        } catch (Exception e) {
            System.out.println("read config exception");
        }
    }

    private Config() {}

    public static Config getInstance() {
        if (config == null) {
            config = new Config();
        }
        return config;
    }

    public Route[] getRoutes() {
        if (routes!=null) return routes.clone();
        else return null;
    }

    public Stop[] getStops() {
        return stops != null ? stops.clone() : new Stop[0];
    }
    public Bus[] getBuses() {
        return buses;
    }

    public User[] getUsers() {
        return users;
    }

    public void adduser(User u){
        int length;
        try {
            length=getUsers().length + 1;
        }catch (NullPointerException e){
            length=1;
        }
        User[] u1 = new User[length];
        if (getUsers()!=null) System.arraycopy(getUsers(), 0, u1, 0, length - 1);
        u1[length - 1] = u;
        setUsers(u1);
    }

    public void addBus(Bus bus) {
        int length = getStops().length + 1;
        Bus[] buses1 = new Bus[length];
        System.arraycopy(getBuses(), 0, buses1, 0, length - 1);
        buses1[length - 1] = bus;
        Tools.getInstance().bubbleSort(buses1);
        setBuses(buses1);
    }

    public void addStop(Stop stop) {
        int length = getStops().length + 1;
        Stop[] stops1 = new Stop[length];
        System.arraycopy(getStops(), 0, stops1, 0, length - 1);
        stops1[length - 1] = stop;
        Tools.getInstance().bubbleSort(stops1);
        setStops(stops1);
    }

    public void addRoute(Route route) {
        int length = getRoutes().length + 1;
        Route[] routes1 = new Route[length];
        System.arraycopy(getRoutes(), 0, routes1, 0, length - 1);
        routes1[length - 1] = route;
        Tools.getInstance().bubbleSort(routes1);
        setRoutes(routes1);
    }

    private void setRoutes(Route[] routes) {
        this.routes = routes;
        writeConfig();
    }

    private void setBuses(Bus[] buses) {
        this.buses = buses;
        refresh();
    }

    private void setStops(Stop[] stops) {
        this.stops = stops;
        refresh();
    }

    private void setUsers(User[] users) {
        Tools.getInstance().bubbleSort(users);
        this.users = users;
        refresh();
    }

    public void refresh(){
        writeConfig();
    }

    private void writeConfig() {
        try {
            WriteToFile.writeObjecttoFile(this, fileURL);
        } catch (IOException e) {
            System.out.println("There is a exception in writing Config procedure!");
        }
    }

    private static void readConfig() throws IOException, ClassNotFoundException {
        config = (Config) WriteToFile.readObjectTOFile(fileURL);
    }

    public static void writeAllAccounts(){
        for (User u: getInstance().getUsers())
            System.out.println(u.getID());
        System.out.println();
    }
}
