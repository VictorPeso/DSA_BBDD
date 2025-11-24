package edu.upc.eetac.dsa.db.orm.model;

public class Employee {

    // ---- ATRIBUTOS ----
    private String name;
    private String surname;
    private String address;
    private String birthDay;
    private int genere;
    private String email;
    private double salary;

    // ---- CONSTRUCTORES ----
    public Employee() {

    }

    public Employee(String  name, String surname, double salary) {
        this(name, surname, "", salary);
    }

    public Employee(String  name, String surname, String email, double salary) {
        this.name = name;
        this.surname = surname;
        this.email = email;
        this.salary = salary;
    }

    // ---- GETTERS ----
    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public String getAddress() {
        return address;
    }

    public String getBirthDay() {
        return birthDay;
    }

    public int getGenere() {
        return genere;
    }

    public String getEmail() {
        return email;
    }

    public double getSalary() {
        return salary;
    }


    // ---- SETTERS ----

    public void setName(String name) {
        this.name = name;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setBirthDay(String birthDay) {
        this.birthDay = birthDay;
    }

    public void setGenere(int genere) {
        this.genere = genere;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "Employee [Name = " + name +", Surename = " + surname +", Address = " + address +", Birth Day = " + birthDay + ", Genere = " + genere + ", Email = " + email + ", Salary = " + salary + "]";
    }
}
