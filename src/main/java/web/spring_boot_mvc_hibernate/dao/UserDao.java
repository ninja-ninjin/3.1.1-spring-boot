package web.spring_boot_mvc_hibernate.dao;

import web.spring_boot_mvc_hibernate.model.User;

import java.util.List;

public interface UserDao {

    List<User> getAllUsers();

    User getUserById(int id);

    void addUser(User user);

    void updateUser(User user);

    void deleteUser(int id);
}
