package web.spring_boot_mvc_hibernate.service;


import web.spring_boot_mvc_hibernate.model.User;

import java.util.List;

public interface UserService {

    List<User> getAllUsers();

    User getUserById(int id);

    void addUser(User user);

    void updateUser(User user);

    void deleteUser(int id);
}
