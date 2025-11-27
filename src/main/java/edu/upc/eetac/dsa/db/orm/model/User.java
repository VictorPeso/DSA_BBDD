package edu.upc.eetac.dsa.db.orm.model;

public class User {

    // ---- ATRIBUTOS ----
    private String username;
    private String password;
    private String email;
    private Integer ActFrag;
    private Integer BestScore;


    // ---- CONSTRUCTORES ----
    public User() {

    }

    public User(String  name, String password, String email, Integer actFrag, Integer bestScore) {
        this.username = name;
        this.password = password;
        this.email = email;
        this.ActFrag = actFrag;
        this.BestScore = bestScore;
    }

    public User(String  name, String password, String email) {
        this.username = name;
        this.password = password;
        this.email = email;
        this.ActFrag = 0;
        this.BestScore = 0;
    }

    // ---- GETTERS ----
    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getEmail() {
        return email;
    }

    public Integer getActFrag() {
        return ActFrag;
    }

    public Integer getBestScore() {
        return BestScore;
    }


    // ---- SETTERS ----
    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setActFrag(Integer actFrag) {
        ActFrag = actFrag;
    }

    public void setBestScore(Integer bestScore) {
        BestScore = bestScore;
    }


    // ---- METHODS ----
    @Override
    public String toString() {
        return "User [username = " + username + ", password = " + password + ", email = " + email + ", ActFrag = " + ActFrag + ", BestScore = " + BestScore + "]";
    }
}
