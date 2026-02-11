import controller.Usercontroller;
import repository.UserRepository;
import repository.UserRepositoryImpl;
import service.UserService;
import service.UserServiceImpl;

public class Main {

    public static void main(String[] args) {

        UserRepository repo = new UserRepositoryImpl();
        UserService service = new UserServiceImpl(repo);
        UserController controller = new UserController(service);

        controller.createUser(1L, "Alice", "alice@mail.com");
        controller.createUser(2L, "Bob", "bob@mail.com");

        System.out.println("Liste des utilisateurs :");
        controller.showAllUsers();

        controller.deleteUser(1L);

        System.out.println("Après suppression :");
        controller.showAllUsers();
    }
}
