package jm.task.core.jdbc.util;

import jm.task.core.jdbc.model.User;
import org.hibernate.Metamodel;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Logger;

public class Util {
    private static final Logger logger = Logger.getLogger(Util.class.getName());  // Добавил логгер для отладки
    private static SessionFactory sessionFactory;

    private static final String URL = "jdbc:mysql://localhost:3306/dbtest?serverTimezone=UTC";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "root";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }

    public static SessionFactory getSessionFactory() {
        if (sessionFactory == null) {
            try {
                Configuration configuration = new Configuration()
                        .setProperty("hibernate.connection.driver_class", "com.mysql.cj.jdbc.Driver")
                        .setProperty("hibernate.connection.url", "jdbc:mysql://localhost:3306/dbtest?serverTimezone=UTC")
                        .setProperty("hibernate.connection.username", "root")
                        .setProperty("hibernate.connection.password", "root")
                        .setProperty("hibernate.dialect", "org.hibernate.dialect.MySQLDialect")
                        .setProperty("hibernate.show_sql", "true")
                        .setProperty("hibernate.hbm2ddl.auto", "none")
                        .setProperty("hibernate.connection.pool_size", "1");

                configuration.addAnnotatedClass(User.class);
                sessionFactory = configuration.buildSessionFactory();

                // Отладка: Проверить, зарегистрирована ли User
                Metamodel metamodel = sessionFactory.getMetamodel();
                if (metamodel.getEntities().stream().anyMatch(e -> e.getName().equals("User"))) {
                    logger.info("Entity User is registered!");
                } else {
                    logger.severe("Entity User is NOT registered! Check annotations in User.java");
                }

            } catch (Throwable ex) {
                logger.severe("Initial SessionFactory creation failed." + ex);
                throw new ExceptionInInitializerError(ex);
            }
        }
        return sessionFactory;
    }
}
