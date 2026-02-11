package controller;

import model.User;
import service.UserService;

public class UserController {

    private UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    public void createUser(Long id, String name, String email) {
        service.addUser(new User(id, name, email));
        System.out.println("Utilisateur ajouté !");
    }

    public void showUser(Long id) {
        System.out.println(service.getUser(id));
    }

    public void showAllUsers() {
        service.getAllUsers().forEach(System.out::println);
    }

    public void deleteUser(Long id) {
        service.deleteUser(id);
        System.out.println("Utilisateur supprimé !");
    }
}
