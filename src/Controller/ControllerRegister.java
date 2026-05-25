/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Model.User.DAOUser;
import Model.User.ModelUser;
import View.User.LoginView;
import View.User.RegisterView;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

public class ControllerRegister {
    private RegisterView view;
    private DAOUser daoUser;

    public ControllerRegister(RegisterView view) {
        this.view = view;
        this.daoUser = new DAOUser();

        // Tombol Daftar
        this.view.getBtnDaftar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                prosesRegister();
            }
        });

        //  Tombol Kembali 
        this.view.getBtnKembali().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                kembaliKeLogin();
            }
        });
    }

    private void prosesRegister() {
        String nama = view.getTxtNama().getText();
        String username = view.getTxtUsername().getText();
        String password = new String(view.getTxtPassword().getPassword());
        String confirmPassword = new String(view.getTxtConfirmPassword().getPassword());

        if (nama.isEmpty() || username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Semua kolom harus diisi!");
            return;
        }
        if (!password.equals(confirmPassword)) {
            JOptionPane.showMessageDialog(view, "Password dan Konfirmasi Password tidak cocok!");
            return;
        }

        ModelUser userBaru = new ModelUser();
        userBaru.setNama(nama);
        userBaru.setUsername(username);
        userBaru.setPassword(password);
        
        daoUser.register(userBaru);
        kembaliKeLogin();
    }

    private void kembaliKeLogin() {
        view.dispose(); 
        
        LoginView loginView = new LoginView();
        new ControllerLogin(loginView);
        loginView.setVisible(true);
    }
}
