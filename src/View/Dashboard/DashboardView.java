package View.Dashboard;

import javax.swing.*;
import java.awt.*;
import Main.JamRealtimeThread;

public class DashboardView extends JFrame {
    private JLabel lblWelcome;
    private JLabel lblJam;
    
    // Label baru untuk Saldo
    private JLabel lblTotalPemasukan;
    private JLabel lblTotalPengeluaran;
    private JLabel lblSaldo;

    private JButton btnPemasukan;
    private JButton btnPengeluaran;
    private JButton btnRiwayat;
    private JButton btnLogout;
    private JButton btnKategori;
    private JButton btnProfile;

    public DashboardView(String namaUser) {
        setTitle("Dashboard - Personal Budget Manager");
        setSize(500, 450); 
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));


        JPanel panelHeader = new JPanel(new GridLayout(2, 1));
        lblWelcome = new JLabel("Selamat Datang, " + namaUser + "!", SwingConstants.CENTER);
        lblWelcome.setFont(new Font("Arial", Font.BOLD, 16));
        lblJam = new JLabel("Waktu: Memuat...", SwingConstants.CENTER);
        lblJam.setFont(new Font("Arial", Font.ITALIC, 12));
        panelHeader.add(lblWelcome);
        panelHeader.add(lblJam);
        

        JPanel panelSaldo = new JPanel(new GridLayout(3, 1, 5, 5));
        panelSaldo.setBorder(BorderFactory.createTitledBorder("Ringkasan Keuangan"));
        
        lblTotalPemasukan = new JLabel("Total Pemasukan: Rp 0");
        lblTotalPemasukan.setForeground(new Color(0, 150, 0)); // Warna Hijau
        
        lblTotalPengeluaran = new JLabel("Total Pengeluaran: Rp 0");
        lblTotalPengeluaran.setForeground(Color.RED); // Warna Merah
        
        lblSaldo = new JLabel("Saldo Saat Ini: Rp 0");
        lblSaldo.setFont(new Font("Arial", Font.BOLD, 14));
        lblSaldo.setForeground(Color.BLUE); // Warna Biru
        
        panelSaldo.add(lblTotalPemasukan);
        panelSaldo.add(lblTotalPengeluaran);
        panelSaldo.add(lblSaldo);


        JPanel panelMenu = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        btnPemasukan = new JButton("Menu Pemasukan");
        btnPengeluaran = new JButton("Menu Pengeluaran");
        btnRiwayat = new JButton("Riwayat Transaksi");
        btnKategori = new JButton("Kelola Kategori");
        panelMenu.add(btnPemasukan);
        panelMenu.add(btnPengeluaran);
        panelMenu.add(btnRiwayat);
        panelMenu.add(btnKategori); 


        JPanel panelTengah = new JPanel(new BorderLayout(10, 10));
        panelTengah.add(panelSaldo, BorderLayout.NORTH);
        panelTengah.add(panelMenu, BorderLayout.CENTER);
        panelTengah.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));


        JPanel panelFooter = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnLogout = new JButton("Logout");
        btnProfile = new JButton("Profil Akun");
        panelFooter.add(btnLogout);
        panelFooter.add(btnProfile);


        add(panelHeader, BorderLayout.NORTH);
        add(panelTengah, BorderLayout.CENTER); 
        add(panelFooter, BorderLayout.SOUTH);

        JamRealtimeThread jamThread = new JamRealtimeThread(lblJam);
        jamThread.start();
    }

  
    public JButton getBtnPemasukan() { return btnPemasukan; }
    public JButton getBtnPengeluaran() { return btnPengeluaran; }
    public JButton getBtnRiwayat() { return btnRiwayat; }
    public JButton getBtnLogout() { return btnLogout; }
    public JButton getBtnKategori() { return btnKategori; }
    public JButton getBtnProfile() { return btnProfile; }

    public JLabel getLblTotalPemasukan() { return lblTotalPemasukan; }
    public JLabel getLblTotalPengeluaran() { return lblTotalPengeluaran; }
    public JLabel getLblSaldo() { return lblSaldo; }
}