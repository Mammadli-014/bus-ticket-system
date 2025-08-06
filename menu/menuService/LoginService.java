package menu.menuService;

import menu.Menu;
import menu.menuServiceInter.ILoginService;
import model.Identifiable;
import model.entity.User;
import panel.common.UserPanel;
import panel.common.UserPanelFactory;
import util.ActiveUserManager;
import util.Config;
import util.Tools;

import java.util.Arrays;
import java.util.Scanner;

import static util.SecurityUtil.hashPassword;

public class LoginService implements ILoginService {

    @Override
    public void process() {
        System.out.println("Enter your id:");
        Scanner scanner = new Scanner(System.in);
        int id = scanner.nextInt();

        System.out.println("Enter your password");
        scanner.nextLine();
        String password = scanner.nextLine();
        User u = (User) Tools.getInstance().binarySearch(id, Config.getInstance().getUsers());

        boolean a = true;
        if (u == null) {
            System.out.println("There is no user with this id");
            a = false;
        } else if (isPasswordTrue(id, password)) {
            ActiveUserManager.setAktifKullanici(u);
            System.out.println("You successfully Loged In\n");
        } else {
            System.out.println("Password is incorrect");
            a = false;
        }

        if (!a) {
            System.out.println("Do you want to go back to the previous page? + or -");
            Scanner scanner1 = new Scanner(System.in);
            String respond = scanner1.nextLine();
            if (respond.equals("+")) {
                Menu.showServices();
                Menu m = Menu.selectMenu();
                m.service();
            } else process();
        } else {
            UserPanelFactory userPanelFactory = new UserPanelFactory();
            UserPanel us = userPanelFactory.getUserPanel();
            us.showMenu();
        }
    }

    private boolean isPasswordTrue(int id, String password) {
        User[] users = Config.getInstance().getUsers();
        User user = (User) Tools.getInstance().binarySearch(id, users);
        return Arrays.equals(user.getHash(), hashPassword(password));
    }

    void loginDirectly(User user) {
        ActiveUserManager.setAktifKullanici(user);
        UserPanelFactory userPanelFactory = new UserPanelFactory();
        UserPanel u = userPanelFactory.getUserPanel();
        u.showMenu();
    }
}
