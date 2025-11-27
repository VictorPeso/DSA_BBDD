package edu.upc.eetac.dsa.db.orm.dao;


import java.util.List;
import edu.upc.eetac.dsa.db.orm.model.*;

public interface IEmployeeDAO {

    public int addUser(String name, String surname, String email);
    public User getEmployee(int employeeID);
    public void updateEmployee(int employeeID, String name, String surname, double salary);
    public void deleteEmployee(int employeeID);
    public List<User> getEmployees();
    public List <User> getEmployeeByDept(int deptId);
}
