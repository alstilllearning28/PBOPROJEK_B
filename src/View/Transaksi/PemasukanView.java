/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package View.Transaksi;

import javax.swing.*;
import java.awt.*;

public class PemasukanView extends JFrame {
    private JComboBox<String> cbKategori;
    private JTextField txtNominal;
    private JTextField txtKeterangan;
    private JButton btnSimpan;
    private JButton btnKembali;

    public PemasukanView() {
        setTitle("Input Pemasukan - Personal Budget Manager");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(5, 1, 5, 5)); 

        // 1. Komponen Dropdown Kategori
        JPanel panelKategori = new JPanel(new FlowLayout());
        panelKategori.add(new JLabel("Kategori: "));
        String[] listKategori = {"1 - Freelance IT", "4 - Lain-lain"}; 
        cbKategori = new JComboBox<>(); 
        panelKategori.add(cbKategori);

        JPanel panelNominal = new JPanel(new FlowLayout());
        panelNominal.add(new JLabel("Nominal (Rp): "));
        txtNominal = new JTextField(15);
        panelNominal.add(txtNominal);

        JPanel panelKeterangan = new JPanel(new FlowLayout());
        panelKeterangan.add(new JLabel("Keterangan: "));
        txtKeterangan = new JTextField(15);
        panelKeterangan.add(txtKeterangan);

        JPanel panelBtn = new JPanel(new FlowLayout());
        btnSimpan = new JButton("Simpan Pemasukan");
        btnKembali = new JButton("Kembali");
        panelBtn.add(btnSimpan);
        panelBtn.add(btnKembali);

        add(new JLabel("FORM TAMBAH PEMASUKAN", SwingConstants.CENTER));
        add(panelKategori);
        add(panelNominal);
        add(panelKeterangan);
        add(panelBtn);
    }

    public JComboBox<String> getCbKategori() { return cbKategori; }
    public JTextField getTxtNominal() { return txtNominal; }
    public JTextField getTxtKeterangan() { return txtKeterangan; }
    public JButton getBtnSimpan() { return btnSimpan; }
    public JButton getBtnKembali() { return btnKembali; }
}
