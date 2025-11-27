package edu.upc.eetac.dsa.db.orm;
import edu.upc.eetac.dsa.db.orm.model.User;
import edu.upc.eetac.dsa.db.orm.util.ObjectHelper;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import java.lang.reflect.InvocationTargetException;

public class ObjectHelperTest {
    @Test
    public void setterTest() throws NoSuchMethodException, InvocationTargetException, IllegalAccessException {
        User e = new User("user1","1234", "info@prueba.com" );

        e.setUsername("Peopito");
        ObjectHelper.setter(e, "username", "Pepito");
        ObjectHelper.setter(e, "password", "4321");

        Assert.assertEquals("Pepito", e.getUsername());
        Assert.assertEquals("4321", e.getPassword());
    }

    @Test
    public void getterTest() throws NoSuchMethodException, InvocationTargetException, IllegalAccessException {
        User e = new User("Pepito","1234", "info@prueba.com" );


        String userName = (String) ObjectHelper.getter(e, "username");
        String email = (String) ObjectHelper.getter(e, "email");


        Assert.assertEquals("Pepito", userName);
        Assert.assertEquals("info@prueba.com", email);
    }
}
