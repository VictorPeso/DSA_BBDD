package edu.upc.eetac.dsa.db.orm;

import edu.upc.eetac.dsa.db.orm.model.User;
import org.junit.Assert;
import org.junit.Test;

public class ORMTest {

    @Test
    public void registerTest() {
        User user = new User("idXXX", "Pepito", "info@gmail.com");
        Session session = FactorySession.openSession(); //url, user, password);
        session.save(user);
        // IEmployeeDAO dao = new EmployeeDAOImpl();
        // dao.addUser("", "", "")
    }

    @Test
    public void loginTest() {
        String url = "127.0.0.1";
        String user = "root";
        String password = "1234";

        User u1 = new User("idXXX", "Pepito", "info@gmail.com");

        Session session = FactorySession.openSession(url, user, password);
        User u2 = (User) session.get(User.class, "idXXX");

        Assert.assertEquals(u1.getUsername(), u2.getUsername());
        Assert.assertEquals(u1.getPassword(), u2.getPassword());
        Assert.assertEquals(u1.getEmail(), u2.getEmail());
    }

    @Test
    public void deleteTest() {
        User user = new User("idXXX", "Pepito", "info@gmail.com");
        Session session = FactorySession.openSession();
        session.delete(user);
    }
}
