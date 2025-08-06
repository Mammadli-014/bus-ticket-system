package service.userServicesInter;

import model.entity.Stop;

public interface AdminServiceInter {

    void enterStopInRoute();
    void createBus();
    void listAllBuses();
    void createRoute();

    Stop createStop();
}
