package edu.upc.eetac.dsa.db.orm;

import edu.upc.eetac.dsa.db.orm.Session;
import edu.upc.eetac.dsa.db.orm.util.ObjectHelper;
import edu.upc.eetac.dsa.db.orm.util.QueryHelper;

import java.sql.*;
import java.util.HashMap;
import java.util.List;


public class SessionImpl implements Session {
    private final Connection conn;

    public SessionImpl(Connection conn) {
        this.conn = conn;
    }

    public void save(Object entity) {
        String insertQuery = QueryHelper.createQueryINSERT(entity);
        // INSERT INTO User (ID, lastName, firstName, address, city) VALUES (0, ?, ?, ?,?)

        PreparedStatement pstm = null;

        try {
            pstm = conn.prepareStatement(insertQuery);
            //pstm.setObject(1, 0);
            int i = 1;
            for (String field: ObjectHelper.getFields(entity)) {
                pstm.setObject(i++, ObjectHelper.getter(entity, field));
            }

            pstm.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    public void close() {
        try {
            if (conn != null && !conn.isClosed()) {
                conn.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


//    @Override
//    public Object get(Class theClass, Object ID) {
//        return null;
//    }

    public Object get(Class theClass, Object ID) {
        String selectQuery = QueryHelper.createQuerySELECT(theClass);
        // SELECT * FROM Users WHERE username = ?
        PreparedStatement pstm = null;
        Object o = null;

        try {
            o = theClass.newInstance();
            pstm = conn.prepareStatement(selectQuery);

            pstm.setObject(1, ID);

            ResultSet res = pstm.executeQuery();

            ResultSetMetaData rsmd = res.getMetaData();
            int numColumns = rsmd.getColumnCount();

            if (res.next()) {
                for (int i = 1; i <= numColumns; i++) { // Columnas empiezan en 1
                    String key = rsmd.getColumnName(i);
                    Object value = res.getObject(i);
                    ObjectHelper.setter(o, key, value);
                }
            }


        } catch (SQLException e) {
            e.printStackTrace();
        } catch (InstantiationException | IllegalAccessException e) {
            throw new RuntimeException(e);
        }

        return o;
/*
        String sql = QueryHelper.createQuerySELECT(theClass);

        Object o = theClass.newInstance();


        ResultSet res = null;

        ResultSetMetaData rsmd = res.getMetaData();

        int numColumns = rsmd.getColumnCount();
        int i=0;

        while (i<numColumns) {
            String key = rsmd.getColumnName(i);
            String value = res.getObject(i);

            ObjectHelper.setter(o, key, value);

        }

*/

    }

    public void update(Object object) {
        String updateQuery = QueryHelper.createQueryUPDATE(object);

        PreparedStatement pstm = null;

        try {
            pstm = conn.prepareStatement(updateQuery);
            // UPDATE User SET lastName = ?, firstName = ?, address = ?, city = ? WHERE id = ?
            String [] fields = ObjectHelper.getFields(object);
            int i = 1;

            // Primero los campos que van en el SET
            for (String field : fields) {
                if (!field.equals(fields[0])) {
                    pstm.setObject(i++, ObjectHelper.getter(object, field));
                }
            }

            Object condition = fields[0];
            pstm.setObject(i, condition);
//
//            // Finalmente el ID para el WHERE
//            Object idValue = ObjectHelper.getIdValue(object); // Asumiendo que tienes este helper
//            pstm.setObject(i, idValue);
//
            pstm.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void delete(Object object) {
        String deleteQuery = QueryHelper.createQueryDELETE(object);
        // DELETE FROM Users WHERE username = ?;

        PreparedStatement pstm = null;

        try {
            pstm = conn.prepareStatement(deleteQuery);

            String idValue = ObjectHelper.getFields(object)[0];
            pstm.setObject(1, ObjectHelper.getter(object, idValue));

            pstm.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Object> findAll(Class theClass) {
        return null;
    }

    public List<Object> findAll(Class theClass, HashMap params) {
     /*   String theQuery = QueryHelper.createSelectFindAll(theClass, params);
        PreparedStatement pstm = null;
        pstm = conn.prepareStatement(theQuery);

        int i=1;
        for (Object value : params.values()) {
            pstm.setObject(i++, value );
        }
        //ResultSet rs = pstm.executeQuery();




        return result;
*/
     return null;
    }

    public List<Object> query(String query, Class theClass, HashMap params) {
        return null;
    }
}
