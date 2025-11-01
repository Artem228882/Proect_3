package jm.task.core.jdbc.service;

import jm.task.core.jdbc.dao.UserDao;
import jm.task.core.jdbc.dao.UserDaoHibernateImpl;
import jm.task.core.jdbc.dao.UserDaoJDBCImpl;
import jm.task.core.jdbc.model.User;
import java.util.List;

public class UserServiceImpl implements UserService {
    private UserDao hibernateDao = new UserDaoHibernateImpl();

    @Override
    public void createUsersTable() {
        hibernateDao.createUsersTable();
    }

    @Override
    public void dropUsersTable() {
        hibernateDao.dropUsersTable();
    }

    @Override
    public void saveUser(String name, String lastName, byte age) {
        hibernateDao.saveUser(name, lastName, age);
    }

    @Override
    public void removeUserById(long id) {
        hibernateDao.removeUserById(id);
    }

    @Override
    public List<User> getAllUsers() {
        return hibernateDao.getAllUsers();
    }

    @Override
    public void cleanUsersTable() {
        hibernateDao.cleanUsersTable();
    }
}
