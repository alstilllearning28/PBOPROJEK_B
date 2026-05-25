package Controller;

import Model.User.DAOUser;
import Model.User.ModelUser;
import View.User.LoginView;
import View.User.RegisterView;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

public class ControllerLogin {
    private LoginView view;
    private DAOUser daoUser;

    public ControllerLogin(LoginView view) {
        this.view = view;
        this.daoUser = new DAOUser(); 

        this.view.getBtnLogin().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                prosesLogin();
            }
        });

        this.view.getBtnRegister().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                view.dispose(); 
                RegisterView registerView = new RegisterView();
                new ControllerRegister(registerView);
                registerView.setVisible(true);
            }
        });
    }

    private void prosesLogin() {
        String username = view.getTxtUsername().getText();
        String password = new String(view.getTxtPassword().getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Username dan Password tidak boleh kosong!");
            return;
        }

        ModelUser userLogon = daoUser.login(username, password);
        
        if (userLogon != null) {
            JOptionPane.showMessageDialog(view, "Login Berhasil!");
            
            Main.Session.setIdUser(userLogon.getId_user());
            Main.Session.setNama(userLogon.getNama());
            
            view.dispose(); 
            View.Dashboard.DashboardView dashboard = new View.Dashboard.DashboardView(userLogon.getNama());
            new ControllerDashboard(dashboard, userLogon.getNama()); 
            dashboard.setVisible(true);
        }
    }
}