import menu.Menu;
import util.Config;

public class Main {
    public static void main(String[] args) {
        //Config.writeAllAccounts();
        Menu.showServices();
        Menu m=Menu.selectMenu();
        m.service();
    }
}