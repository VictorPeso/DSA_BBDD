package edu.upc.eetac.dsa.db.orm.model;

public class Partida {

    // ---- ATRIBUTOS ----
    private int ID;
    private String name;

    // ---- CONSTRUCTORES ----
    public Partida() {

    }

    public Partida(int id, String name) {
        this.ID = id;
        this.name = name;
    }

    // ---- GETTERS ----
    public int getID() {
        return ID;
    }

    public String getName() {
        return name;
    }

    // ---- SETTERS ----
    public void setID(int ID) {
        this.ID = ID;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Partida [ID = " + ID +", Name = " + name + "]";
    }
}

