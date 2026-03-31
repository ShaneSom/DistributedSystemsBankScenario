package service;

import database.UserDAO;
import model.User;
import util.PasswordUtil;

public class AuthService {
    private final UserDAO userDAO;

    public AuthService(UserDAO userDAO) {
        this.userDAO = userDAO;
    }

    public String register(String username, String password) {
        if (userDAO.findByUsername(username) != null) {
            return "ERROR Username already exists";
        }

        String hash = PasswordUtil.hashPassword(password);
        boolean created = userDAO.createUser(username, hash);

        return created ? "SUCCESS User registered" : "ERROR Registration failed";
    }

    public User login(String username, String password) {
        User user = userDAO.findByUsername(username);

        if (user == null) {
            return null;
        }

        String hash = PasswordUtil.hashPassword(password);
        if (!user.getPasswordHash().equals(hash)) {
            return null;
        }

        return user;
    }
}