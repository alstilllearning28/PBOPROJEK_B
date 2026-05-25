package Controller;

import View.Dashboard.DashboardView;
import View.Transaksi.PemasukanView;
import View.User.LoginView;
import Model.Transaksi.DAOTransaksi;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

public class ControllerDashboard {
    private DashboardView view;
    private String namaUserAktif;
    private DAOTransaksi daoTransaksi; 

    public ControllerDashboard(DashboardView view, String namaUserAktif) {
        this.view = view;
        this.namaUserAktif = namaUserAktif;
        this.daoTransaksi = new DAOTransaksi(); 

        loadDataSaldo();

        this.view.getBtnLogout().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) { prosesLogout(); }
        });

        this.view.getBtnPemasukan().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                view.dispose(); 
                PemasukanView pView = new PemasukanView();
                new ControllerPemasukan(pView, namaUserAktif); 
                pView.setVisible(true);
            }
        });

        this.view.getBtnPengeluaran().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                view.dispose(); 
                View.Transaksi.PengeluaranView pengView = new View.Transaksi.PengeluaranView();
                new ControllerPengeluaran(pengView, namaUserAktif);
                pengView.setVisible(true);
            }
        });
        
        this.view.getBtnRiwayat().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                view.dispose();
                View.Transaksi.RiwayatView rView = new View.Transaksi.RiwayatView();
                new ControllerRiwayat(rView, namaUserAktif);
                rView.setVisible(true);
            }
        });
        
        this.view.getBtnKategori().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                view.dispose();
                View.Kategori.KategoriView kView = new View.Kategori.KategoriView();
                new ControllerKategori(kView, namaUserAktif);
                kView.setVisible(true);
            }
        });

        this.view.getBtnProfile().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                view.dispose();
                View.User.ProfileView profView = new View.User.ProfileView();
                new ControllerProfile(profView, namaUserAktif);
                profView.setVisible(true);
            }
        });
    }
    
    private void loadDataSaldo() {
        int userId = Main.Session.getIdUser(); 
        double totalPemasukan = daoTransaksi.getTotalPemasukan(userId);
        double totalPengeluaran = daoTransaksi.getTotalPengeluaran(userId);
        double saldoAkhir = totalPemasukan - totalPengeluaran;
        
        view.getLblTotalPemasukan().setText("Total Pemasukan: Rp " + totalPemasukan);
        view.getLblTotalPengeluaran().setText("Total Pengeluaran: Rp " + totalPengeluaran);
        view.getLblSaldo().setText("Saldo Saat Ini: Rp " + saldoAkhir);
    }

    private void prosesLogout() {
        int konfirmasi = JOptionPane.showConfirmDialog(view, 
                "Apakah Anda yakin ingin keluar?", "Konfirmasi Logout", JOptionPane.YES_NO_OPTION);
                
        if (konfirmasi == JOptionPane.YES_OPTION) {
            Main.Session.setIdUser(0); 
            Main.Session.setNama(null);
            
            view.dispose(); 
            LoginView loginView = new LoginView();
            new ControllerLogin(loginView); 
            loginView.setVisible(true);
        }
    }
}