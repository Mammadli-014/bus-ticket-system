package service.userService;

import service.userServicesInter.UserServiceInter;
import util.ActiveUserManager;

import java.util.Scanner;

public class UserService implements UserServiceInter {
    private static UserService userServie=null;

    private UserService(){}
    public static UserService getInstance(){
        if (userServie == null){
            userServie =new UserService();
        }
        return userServie;
    }


    @Override
    public void changePassword() {
        Scanner scanner=new Scanner(System.in);
        System.out.println("Enter new password");
        String newPassword=scanner.nextLine();
        ActiveUserManager.getAktifKullanici().changePassword(newPassword);
        System.out.println("Password has been changed succesfully");
    }
}
