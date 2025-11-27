package edu.upc.eetac.dsa.db.orm.util;


import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import edu.upc.eetac.dsa.db.orm.model.User;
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


    public static void setter(Object instance, String propertyName, Object value) {
        String setterName = "NotCalledSetterMethod";
        try {
            // Construimos el nombre del setter: set + Propiedad
            setterName = "set" + Character.toUpperCase(propertyName.charAt(0)) + propertyName.substring(1);

            //Class<?> clazz = instance.getClass();
            //Class<?> paramType = value.getClass();

            // Obtenim la classe i el mètode getter
            Method setter = instance.getClass().getMethod(setterName, value.getClass());

            // Invocamos el setter
            setter.invoke(instance, value);

            //logger.info("UPDATED " + instance.getClass().getSimpleName() + " TO " + instance.toString());

        } catch (NoSuchMethodException e) {
            throw new RuntimeException(
                    "No existe el setter '" + setterName + "' con parámetro de tipo "
                            + value.getClass().getName(), e
            );

        } catch (IllegalAccessException e) {
            throw new RuntimeException(
                    "No tienes acceso para invocar el setter '" + setterName + "'", e
            );

        } catch (InvocationTargetException e) {
            Throwable causa = e.getCause();
            throw new RuntimeException(
                    "El setter '" + setterName + "' lanzó una excepción interna: "
                            + causa.getMessage(), causa
            );
        }
    }

    public static Object getter(Object instance, String propertyName) {
        String getterName = "NotCalledGetterMethod";
        try {
            getterName = "get" + Character.toUpperCase(propertyName.charAt(0)) + propertyName.substring(1);

            // Obtenim la classe i el mètode getter
            Method getter = instance.getClass().getMethod(getterName);

            // Invoquem el getter sense paràmetres
            //logger.info("CONSULTED " + instance.getClass().getSimpleName() + " WITH " + instance.toString());
            return getter.invoke(instance);

        } catch (NoSuchMethodException e) {
            throw new RuntimeException(
                    "No existe el getter '" + getterName + "'", e
            );

        } catch (IllegalAccessException e) {
            throw new RuntimeException(
                    "No tienes acceso para invocar el getter '" + getterName + "'", e
            );

        } catch (InvocationTargetException e) {
            Throwable causa = e.getCause();
            throw new RuntimeException(
                    "El getter '" + getterName + "' lanzó una excepción interna: "
                            + causa.getMessage(), causa
            );
        }
    }
}



// Method // invoke
// property="name";
// value ="toni"
        /*Employee e =
                e.setName("toni")
          */

/*        User e = new User();
        try {
            if (object.getClass() == e.getClass()) {
                e = (User) object;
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
                    e.setPassword((String) value);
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
        }*/