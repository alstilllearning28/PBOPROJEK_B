package Main;

import View.User.LoginView;
import Controller.ControllerLogin;

public class Main {
    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                LoginView loginView = new LoginView();
                new ControllerLogin(loginView); 
                loginView.setVisible(true);
            }
        });
    }
}