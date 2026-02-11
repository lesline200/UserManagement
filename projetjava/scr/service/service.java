package main.java.demo;

import java.util.List;

public interface UserService {

    void addUser(User user);

    User getUser(Long id);

    List<User> getAllUsers();

    void deleteUser(Long id);
}
