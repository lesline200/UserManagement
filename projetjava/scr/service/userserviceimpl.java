package main.java.demo;

import java.util.List;

public interface userservice {

    void addUser(User user);

    User getUser(Long id);

    List<User> getAllUsers();

    void deleteUser(Long id);
}

// implementation de l'interface User

public class UserServiceImpl implements userservice {

    private UserRepository repository;

    public UserServiceImpl(UserRepository repository) {
        this.repository = repository;
    }

    @Override
    public void addUser(User user) {
        repository.save(user);
    }

    @Override
    public User getUser(Long id) {
        return ((Object) repository.findById(id))
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    @Override
    public List<User> getAllUsers() {
        return repository.findAll();
    }

    @Override
    public void deleteUser(Long id) {
        repository.delete(id);
    }
}
