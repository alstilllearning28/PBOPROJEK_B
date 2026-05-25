/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package View.User;

import javax.swing.*;
import java.awt.*;

public class ProfileView extends JFrame {
    private JTextField txtNama;
    private JTextField txtUsername;
    private JTextField txtPassword; 
    
    private JButton btnSimpan;
    private JButton btnKembali;

    public ProfileView() {
        setTitle("Profil Akun - Personal Budget Manager");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(5, 1, 10, 10));

    
        JPanel panelNama = new JPanel(new FlowLayout());
        panelNama.add(new JLabel("Nama Lengkap: "));
        txtNama = new JTextField(15);
        panelNama.add(txtNama);

        JPanel panelUsername = new JPanel(new FlowLayout());
        panelUsername.add(new JLabel("Username: "));
        txtUsername = new JTextField(15);
        panelUsername.add(txtUsername);

        JPanel panelPassword = new JPanel(new FlowLayout());
        panelPassword.add(new JLabel("Password Baru: "));
        txtPassword = new JTextField(15);
        panelPassword.add(txtPassword);

      
        JPanel panelBtn = new JPanel(new FlowLayout());
        btnSimpan = new JButton("Simpan Perubahan");
        btnKembali = new JButton("Kembali ke Dashboard");
        panelBtn.add(btnSimpan);
        panelBtn.add(btnKembali);

       
        add(new JLabel("EDIT PROFIL & PASSWORD", SwingConstants.CENTER));
        add(panelNama);
        add(panelUsername);
        add(panelPassword);
        add(panelBtn);
    }

    public JTextField getTxtNama() { return txtNama; }
    public JTextField getTxtUsername() { return txtUsername; }
    public JTextField getTxtPassword() { return txtPassword; }
    public JButton getBtnSimpan() { return btnSimpan; }
    public JButton getBtnKembali() { return btnKembali; }
}
