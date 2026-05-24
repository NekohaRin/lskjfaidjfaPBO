package Controller;

import Model.User;
import Interface.UserImplement;
import Model.UserSession;
public class ControllerUser {
    private UserImplement userDAO;

    public ControllerUser(UserImplement userDAO) {
        this.userDAO = userDAO;
    }

    public boolean authenticate(String username, String password) {
    User user = new User(username, password);
    boolean valid = userDAO.login(user);
    if (valid) {
        // Simpan user ke session
        UserSession.setUser(user);
    }
    return valid;
}

    public boolean register(String username, String password) {
        User user = new User(username, password);
        return userDAO.register(user);
    }
}
