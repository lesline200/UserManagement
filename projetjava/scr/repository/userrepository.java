

import java.util.List;
import java.util.Optional;

public interface userrepository {
    void save(User user);
    Optional<User> findById(Long id);
    List<User> findAll();
    void delete(Long id);
}
