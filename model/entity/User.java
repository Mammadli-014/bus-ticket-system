package model.entity;

import model.Identifiable;
import model.enums.UserModel;
import util.Config;
import util.Tools;

import java.io.Serializable;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;

import static util.SecurityUtil.hashPassword;

public class User implements Identifiable, Serializable {
    private static final long serialVersionUID = 1L;
    private final int id;
    private String nickName;
    private transient String password;
    private byte[] passwordHash;
    private UserModel userModel;

    public User(String nickName,String password, UserModel userEnum) {
        id= Tools.getInstance().idGenerator("USER");
        this.nickName=nickName;
        this.password = password;
        this.passwordHash=hashPassword(password);
        this.userModel = userEnum;
        Config.getInstance().adduser(this);
    }

    public String getNickName() {
        return nickName;
    }

    public void setNickName(String nickName) {
        this.nickName = nickName;
    }

    @Override
    public int getID() {
        return id;
    }
    @Override
    public void setID(int id) {
        
    }

    public byte[] getHash(){
        return this.passwordHash;
    }

    public void changePassword(String password) {
        this.password = password;
        this.passwordHash=hashPassword(password);
        Config.getInstance().refresh();
    }

    public UserModel getUserModel() {
        return userModel;
    }

}
