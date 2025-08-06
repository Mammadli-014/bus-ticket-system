package menu.menuService;

import model.entity.User;
import model.enums.UserModel;
import menu.menuServiceInter.ISignUpService;

import java.util.Scanner;

public class SignupService implements ISignUpService {
    public void process(){
        Scanner scanner=new Scanner(System.in);
        System.out.println("User type? 1)Admin 2)Customer");
        int respond= scanner.nextInt();
        UserModel u = null;
        if (respond==1){
            u=UserModel.ADMIN;
        } else if (respond==2) {
            u=UserModel.USER;
        }

        scanner=new Scanner(System.in);
        System.out.println("User name:");
        String name=scanner.nextLine();

        System.out.println("User password");
        String password=scanner.nextLine();

        User user=new User(name,password,u);
        System.out.println("You have been succesfully signud up!");
        System.out.println("Your ID:"+user.getID());
        LoginService loginService = new LoginService();
        loginService.loginDirectly(user);
    }

}
