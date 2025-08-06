package panel.common;

import panel.AdminPanel;
import panel.CustomerPanel;
import panel.common.UserPanel;
import util.ActiveUserManager;

public class UserPanelFactory {
    public UserPanel getUserPanel(){
        if (ActiveUserManager.isAdmin()) return new AdminPanel();
        else return new CustomerPanel();
    }
}
