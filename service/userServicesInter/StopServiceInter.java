package service.userServicesInter;

import model.entity.Stop;

public interface StopServiceInter {
    void setStopID(Stop stop,int num);

    void setStopName(Stop stop,String name);

    Stop findStopByID(int num);

    void listAllStops();
}
