package util;

import model.entity.User;
import model.enums.UserModel;

public class ActiveUserManager {
    private static User aktifKullanici = null;
    public static ActiveUserManager activeUserManager=null;
    private ActiveUserManager(){}

    public static ActiveUserManager getInstance(){
        if(activeUserManager == null){
            activeUserManager=new ActiveUserManager();
        }return activeUserManager;
    }

    public static void setAktifKullanici(User user) {
        aktifKullanici = user;
    }

    public static User getAktifKullanici() {
        return aktifKullanici;
    }

    public static void clear() {
        aktifKullanici = null;
    }

    public static boolean isAdmin() {
        if (aktifKullanici !=null) return UserModel.ADMIN==aktifKullanici.getUserModel();
        else return false;
    }
}
