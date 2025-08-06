package model;

import util.ActiveUserManager;

public class Entity implements Identifiable{
    protected int id;

    public Entity(int id) {
        this.id=id;
    }
    @Override
    public int getID() {
        return id;
    }
    public void setID(int id){
        if (ActiveUserManager.isAdmin()) this.id=id;
    }
}
