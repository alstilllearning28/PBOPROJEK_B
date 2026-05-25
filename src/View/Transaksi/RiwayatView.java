/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package View.Transaksi;

import javax.swing.*;
import java.awt.*;

public class RiwayatView extends JFrame {
    private JTable tabelRiwayat;
    private JButton btnKembali;

    public RiwayatView() {
        setTitle("Riwayat Transaksi - Personal Budget Manager");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

   
        JLabel lblJudul = new JLabel("RIWAYAT TRANSAKSI", SwingConstants.CENTER);
        lblJudul.setFont(new Font("Arial", Font.BOLD, 16));
        add(lblJudul, BorderLayout.NORTH);

        tabelRiwayat = new JTable();
        JScrollPane scrollPane = new JScrollPane(tabelRiwayat);
        add(scrollPane, BorderLayout.CENTER);

        JPanel panelBawah = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnKembali = new JButton("Kembali ke Dashboard");
        panelBawah.add(btnKembali);
        add(panelBawah, BorderLayout.SOUTH);
    }

    public JTable getTabelRiwayat() { return tabelRiwayat; }
    public JButton getBtnKembali() { return btnKembali; }
}
