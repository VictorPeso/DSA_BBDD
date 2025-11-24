package edu.upc.eetac.dsa.db.orm.model;

public class Deparment {

    // ---- ATRIBUTOS ----
    private String name;
    private String description;

    // ---- CONSTRUCTORES ----
    public Deparment() {

    }
    public Deparment(String name, String description) {
        this.name = name;
        this.description = description;
    }

    // ---- GETTERS ----
    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    // ---- SETTERS ----
    public void setName(String name) {
        this.name = name;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return "Deparment [Name = " + name +", Description = " + description + "]";
    }
}