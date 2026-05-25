/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package View.User;

import javax.swing.*;
import java.awt.*;

public class RegisterView extends JFrame {
    // Deklarasi Komponen
    private JTextField txtNama;
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JPasswordField txtConfirmPassword;
    private JButton btnDaftar;
    private JButton btnKembali;

    public RegisterView() {
        // 1. Setup Dasar Frame
        setTitle("Register - Personal Budget Manager");
        setSize(400, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); 
        setLayout(new GridLayout(6, 1, 5, 5)); 

   
        JPanel panelNama = new JPanel(new FlowLayout());
        panelNama.add(new JLabel("Nama Lengkap: "));
        txtNama = new JTextField(15);
        panelNama.add(txtNama);

        JPanel panelUser = new JPanel(new FlowLayout());
        panelUser.add(new JLabel("Username: "));
        txtUsername = new JTextField(15);
        panelUser.add(txtUsername);

        JPanel panelPass = new JPanel(new FlowLayout());
        panelPass.add(new JLabel("Password: "));
        txtPassword = new JPasswordField(15);
        panelPass.add(txtPassword);

        JPanel panelConfirm = new JPanel(new FlowLayout());
        panelConfirm.add(new JLabel("Konfirmasi: "));
        txtConfirmPassword = new JPasswordField(15);
        panelConfirm.add(txtConfirmPassword);

   
        JPanel panelBtn = new JPanel(new FlowLayout());
        btnDaftar = new JButton("Daftar Sekarang");
        btnKembali = new JButton("Kembali ke Login");
        panelBtn.add(btnDaftar);
        panelBtn.add(btnKembali);

    
        add(new JLabel("REGISTRASI AKUN BARU", SwingConstants.CENTER));
        add(panelNama);
        add(panelUser);
        add(panelPass);
        add(panelConfirm);
        add(panelBtn);
    }

 
    public JTextField getTxtNama() { return txtNama; }
    public JTextField getTxtUsername() { return txtUsername; }
    public JPasswordField getTxtPassword() { return txtPassword; }
    public JPasswordField getTxtConfirmPassword() { return txtConfirmPassword; }
    public JButton getBtnDaftar() { return btnDaftar; }
    public JButton getBtnKembali() { return btnKembali; }
}
