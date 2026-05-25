/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package View.User;

import javax.swing.*;
import java.awt.*;

public class LoginView extends JFrame {
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnLogin;
    private JButton btnRegister;

    public LoginView() {
       
        setTitle("Login - Personal Budget Manager");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); 
        setLayout(new GridLayout(4, 1, 5, 5));

     
        JPanel panelUser = new JPanel(new FlowLayout());
        panelUser.add(new JLabel("Username: "));
        txtUsername = new JTextField(15);
        panelUser.add(txtUsername);

    
        JPanel panelPass = new JPanel(new FlowLayout());
        panelPass.add(new JLabel("Password: "));
        txtPassword = new JPasswordField(15);
        panelPass.add(txtPassword);

       
        JPanel panelBtn = new JPanel(new FlowLayout());
        btnLogin = new JButton("Login");
        btnRegister = new JButton("Register Akun");
        panelBtn.add(btnLogin);
        panelBtn.add(btnRegister);

    
        add(new JLabel("LOGIN SYSTEM", SwingConstants.CENTER));
        add(panelUser);
        add(panelPass);
        add(panelBtn);
    }


    public JTextField getTxtUsername() { return txtUsername; }
    public JPasswordField getTxtPassword() { return txtPassword; }
    public JButton getBtnLogin() { return btnLogin; }
    public JButton getBtnRegister() { return btnRegister; }
}
