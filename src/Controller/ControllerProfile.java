package Controller;

import Model.User.DAOUser;
import Model.User.ModelUser;
import View.User.ProfileView;
import View.Dashboard.DashboardView;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

public class ControllerProfile {
    private ProfileView view;
    private DAOUser daoUser;
    private String namaUserAktif;

    public ControllerProfile(ProfileView view, String namaUserAktif) {
        this.view = view;
        this.daoUser = new DAOUser();
        this.namaUserAktif = namaUserAktif;

        loadProfileData();

        this.view.getBtnSimpan().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                simpanProfile();
            }
        });

        this.view.getBtnKembali().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                view.dispose();
                DashboardView dashboard = new DashboardView(namaUserAktif);
                new ControllerDashboard(dashboard, namaUserAktif);
                dashboard.setVisible(true);
            }
        });
    }

    private void loadProfileData() {
        int userId = Main.Session.getIdUser(); 
        ModelUser user = daoUser.getUserById(userId);
        if (user != null) {
            view.getTxtNama().setText(user.getNama());
            view.getTxtUsername().setText(user.getUsername());
            view.getTxtPassword().setText(user.getPassword());
        }
    }

    private void simpanProfile() {
        String nama = view.getTxtNama().getText();
        String username = view.getTxtUsername().getText();
        String password = view.getTxtPassword().getText();

        if (nama.isEmpty() || username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Semua kolom harus diisi!");
            return;
        }

        ModelUser userUpdate = new ModelUser();
        userUpdate.setId_user(Main.Session.getIdUser()); 
        userUpdate.setNama(nama);
        userUpdate.setUsername(username);
        userUpdate.setPassword(password);

        if (daoUser.updateProfile(userUpdate)) {
            JOptionPane.showMessageDialog(view, "Profil berhasil diupdate! Nama baru akan terlihat saat Anda login ulang.");
            this.namaUserAktif = nama; 
            Main.Session.setNama(nama); 
        }
    }
}