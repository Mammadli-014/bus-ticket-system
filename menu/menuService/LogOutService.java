package menu.menuService;

import menu.Menu;
import menu.menuServiceInter.ILogOutService;
import util.ActiveUserManager;

public class LogOutService implements ILogOutService {
    @Override
    public void process() {
        ActiveUserManager.clear();
        System.out.println("You loged out successfully");
        Menu.showServices();
        Menu.selectMenu().service();
    }
}
