package edu.upc.eetac.dsa.db.orm.util;


import java.lang.reflect.Field;
import java.lang.reflect.Method;

import edu.upc.eetac.dsa.db.orm.model.Employee;
import org.apache.log4j.Logger;

public class ObjectHelper {
    final static Logger logger = Logger.getLogger(ObjectHelper.class);

    public static String[] getFields(Object entity) {

        Class theClass = entity.getClass();

        Field[] fields = theClass.getDeclaredFields();

        String[] sFields = new String[fields.length];
        int i=0;

        for (Field f: fields) sFields[i++]=f.getName();

        return sFields;

    }


    public static void setter(Object object, String property, Object value) {
        // Method // invoke
        // property="name";
        // value ="toni"
        /*Employee e =
                e.setName("toni")
          */
        Employee e = new Employee();
        try {
            if (object.getClass() == e.getClass()) {
                e = (Employee) object;
            }
            else {
                throw new Exception("El objecto introducido no es un Employee.");
            }
            switch (property) {
                case "name":
                    e.setName((String) value);
                    logger.info("Name Updated");
                    break;

                case "surname":
                    e.setSurname((String) value);
                    logger.info("Surname Updated");
                    break;

                case "address":
                    e.setAddress((String) value);
                    logger.info("Address Updated");
                    break;

                case "birthDay":
                    e.setBirthDay((String) value);
                    logger.info("Name Updated");
                    break;

                case "genere":
                    e.setGenere((int) value);
                    logger.info("Genere Updated");
                    break;

                case "email":
                    e.setEmail((String) value);
                    logger.info("Email Updated");
                    break;

                case "salary":
                    e.setSalary((double) value);
                    logger.info("Salary Updated");
                    break;

                default:
                    throw new Exception("No existe la propiedad.");
            }
        } catch (Exception exception) {
            logger.info("Se capturó una excepción: " + exception.getMessage());
        }
    }

    public static Object getter(Object object, String property) {
        Employee e = new Employee();
        Object res = null;
        try {
            if (object.getClass() == e.getClass()) {
                e = (Employee) object;
            }
            else {
                throw new Exception("El objecto introducido no es un Employee.");
            }
            switch (property) {
                case "name":
                    res = e.getName();
                    logger.info("Name Returned");
                    break;

                case "surname":
                    res = e.getSurname();
                    logger.info("Name Returned");
                    break;

                case "address":
                    res = e.getAddress();
                    logger.info("Name Returned");
                    break;

                case "birthDay":
                    res = e.getBirthDay();
                    logger.info("Name Returned");
                    break;

                case "genere":
                    res = e.getGenere();
                    logger.info("Name Returned");
                    break;

                case "email":
                    res = e.getEmail();
                    logger.info("Name Returned");
                    break;

                case "salary":
                    res = e.getSalary();
                    logger.info("Name Returned");
                    break;

                default:
                    throw new Exception("No existe la propiedad.");
            }
        } catch (Exception exception) {
            logger.info("Se capturó una excepción: " + exception.getMessage());
        }

        return res;
    }
}
