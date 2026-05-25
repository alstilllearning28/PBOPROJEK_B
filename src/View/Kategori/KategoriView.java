/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package View.Kategori;

import javax.swing.*;
import java.awt.*;

public class KategoriView extends JFrame {
    private JTextField txtIdKategori;
    private JTextField txtNamaKategori;
    private JComboBox<String> cbJenis;
    
    private JButton btnTambah;
    private JButton btnUbah;
    private JButton btnHapus;
    private JButton btnBersihkan;
    private JButton btnKembali;
    
    private JTable tabelKategori;

    public KategoriView() {
        setTitle("Kelola Kategori - Personal Budget Manager");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // 1. Panel Form (Atas)
        JPanel panelForm = new JPanel(new GridLayout(3, 2, 5, 5));
        panelForm.setBorder(BorderFactory.createTitledBorder("Form Kategori"));
        
        panelForm.add(new JLabel("ID Kategori (Otomatis):"));
        txtIdKategori = new JTextField();
        txtIdKategori.setEditable(false);
        panelForm.add(txtIdKategori);

        panelForm.add(new JLabel("Nama Kategori:"));
        txtNamaKategori = new JTextField();
        panelForm.add(txtNamaKategori);

        panelForm.add(new JLabel("Jenis Transaksi:"));
        String[] listJenis = {"Pemasukan", "Pengeluaran"};
        cbJenis = new JComboBox<>(listJenis);
        panelForm.add(cbJenis);

        tabelKategori = new JTable();
        JScrollPane scrollPane = new JScrollPane(tabelKategori);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Data Kategori"));

     
        JPanel panelBtn = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        btnTambah = new JButton("Tambah");
        btnUbah = new JButton("Ubah");
        btnHapus = new JButton("Hapus");
        btnBersihkan = new JButton("Bersihkan Form");
        btnKembali = new JButton("Kembali ke Dashboard");
        
        panelBtn.add(btnTambah);
        panelBtn.add(btnUbah);
        panelBtn.add(btnHapus);
        panelBtn.add(btnBersihkan);
        panelBtn.add(btnKembali);

    
        add(panelForm, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(panelBtn, BorderLayout.SOUTH);
    }

    public JTextField getTxtIdKategori() { return txtIdKategori; }
    public JTextField getTxtNamaKategori() { return txtNamaKategori; }
    public JComboBox<String> getCbJenis() { return cbJenis; }
    public JButton getBtnTambah() { return btnTambah; }
    public JButton getBtnUbah() { return btnUbah; }
    public JButton getBtnHapus() { return btnHapus; }
    public JButton getBtnBersihkan() { return btnBersihkan; }
    public JButton getBtnKembali() { return btnKembali; }
    public JTable getTabelKategori() { return tabelKategori; }
}
