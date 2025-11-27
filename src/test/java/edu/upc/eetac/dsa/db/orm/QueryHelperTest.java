package edu.upc.eetac.dsa.db.orm;

import edu.upc.eetac.dsa.db.orm.model.*;

import edu.upc.eetac.dsa.db.orm.util.ObjectHelper;
import edu.upc.eetac.dsa.db.orm.util.QueryHelper;
import org.junit.Assert;
import org.junit.Test;

import java.util.HashMap;
import org.apache.log4j.Logger;

public class QueryHelperTest {

    final static Logger logger = Logger.getLogger(QueryHelperTest.class);

    @Test
    public void testQueryINSERT() {
        String s1 = "INSERT INTO User (username, password, email, ActFrag, BestScore) VALUES (?, ?, ?, ?, ?)";
        String s2 = QueryHelper.createQueryINSERT(new User("Juan", "lopez", "juan@upc.edu"));

        Assert.assertEquals(s1, s2);

        s1 = "INSERT INTO GameObject (id, nombre, descripcion, tipo, precio) VALUES (?, ?, ?, ?, ?)";
        s2 = QueryHelper.createQueryINSERT(new GameObject("X", "X2", "X3", 100));

        Assert.assertEquals(s1, s2);
    }


    @Test
    public void testQuerySELECT() {
        String s1 = "SELECT * FROM User WHERE username = ?";
        String s2 = QueryHelper.createQuerySELECT(User.class);

        Assert.assertEquals(s1, s2);

        s1 = "SELECT * FROM GameObject WHERE id = ?";
        s2 = QueryHelper.createQuerySELECT(GameObject.class);

        Assert.assertEquals(s1, s2);
    }

    @Test
    public void testQueryUPDATE() {
        String s1 = "UPDATE User SET password = ?, email = ?, ActFrag = ?, BestScore = ? WHERE username = ?";
        String s2 = QueryHelper.createQueryUPDATE(new User("Juan", "lopez", "juan@upc.edu"));

        Assert.assertEquals(s1, s2);

        s1 = "UPDATE GameObject SET nombre = ?, descripcion = ?, tipo = ?, precio = ? WHERE id = ?";
        s2 = QueryHelper.createQueryUPDATE(new GameObject("X", "X2", "X3", 100));

        Assert.assertEquals(s1, s2);
    }

    @Test
    public void testQueryDELETE() {
        // DELETE FROM User WHERE id = ?
        String s1 = "DELETE FROM User WHERE username = ?";
        String s2 = QueryHelper.createQueryDELETE(new User("Juan", "lopez", "juan@upc.edu"));

        Assert.assertEquals(s1, s2);

        s1 = "DELETE FROM GameObject WHERE id = ?";
        s2 = QueryHelper.createQueryDELETE(new GameObject("X", "X2", "X3", 100));

        Assert.assertEquals(s1, s2);
    }


    @Test
    public void testQueryFindAll() {

        HashMap<String, String> hs = new HashMap<String, String>();
        hs.put("username", "toni");

        Assert.assertEquals("SELECT * FROM Employee WHERE 1=1 AND username=?",
                QueryHelper.createSelectFindAll(User.class, hs));
    }

    @Test
    public void testQueryFindAll2() {

        HashMap<String, String> hs = new HashMap();
        hs.put("categoria", "defensa");
        hs.put("color", "rojo");

        String theQuery = QueryHelper.createSelectFindAll(User.class, hs);
        System.out.println(theQuery);
        Assert.assertEquals("SELECT * FROM Employee WHERE 1=1 AND color=? AND categoria=?", theQuery);
    }
}
