package service.userServicesInter;

import model.entity.Route;

public interface RouteServiceInter {
    Route findRouteByID(int id);

    void setMinutesPerStop(Route route);

    void setPricePerStop(Route route);
}
