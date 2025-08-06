package model.entity;

import model.Entity;
import util.ActiveUserManager;
import util.Config;

import java.io.Serializable;
import java.util.Scanner;

public class Stop extends Entity implements Serializable {
    private String name;
    private int stopNo;

    public Stop(String name, int stopNo) {
        super(stopNo);
        this.name = name;
        Config.getInstance().addStop(this);
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name =(ActiveUserManager.isAdmin())? name:this.name;
    }
    public int getStopNo() {
        return stopNo;
    }
    public void setStopNo(int stopNo) {
        this.stopNo = (ActiveUserManager.isAdmin())?stopNo:this.stopNo;
    }

    public String toString(){
        StringBuilder stringBuilder=new StringBuilder();
        stringBuilder.append("Stop name :"+getName());
        stringBuilder.append("Stop no:"+getStopNo());
        return stringBuilder.toString();
    }
}
