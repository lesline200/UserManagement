

import java.util.List;

public class usercontroller {

    private UserService service;

    public usercontroller(UserService service) {
        this.service = service;
    }

    public void addUser(User u) {
        service.addUser(u);
        System.out.println("Utilisateur ajouté : " + u);
    }

    public void listUsers() {
        List<User> users = service.getAllUsers();
        users.forEach(System.out::println);
    }

    public void deleteUser(Long id) {
        service.deleteUser(id);
        System.out.println("Utilisateur supprimé avec id=" + id);
    }

    public void getUser(Long id) {
        User u = service.getUser(id);
        if (u != null) System.out.println(u);
        else System.out.println("Utilisateur non trouvé");
    }
}
