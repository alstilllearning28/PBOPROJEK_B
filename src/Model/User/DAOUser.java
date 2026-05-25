package Model.User;

import Model.Connector;
import java.sql.*;
import javax.swing.JOptionPane;

public class DAOUser implements InterfaceDAOUser {
    Connection connection;
    
    public DAOUser() {
        connection = Connector.getConnection();
    }

    @Override
    public void register(ModelUser user) {
        try {
            String sql = "INSERT INTO users (nama, username, password) VALUES (?, ?, ?)";
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setString(1, user.getNama());
            statement.setString(2, user.getUsername());
            statement.setString(3, user.getPassword());
            statement.executeUpdate();
            JOptionPane.showMessageDialog(null, "Registrasi Berhasil! Silakan Login.");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Gagal Registrasi: " + ex.getMessage());
        }
    }

    @Override
    public ModelUser login(String username, String password) {
        ModelUser user = null; 
        try {
            String sql = "SELECT * FROM users WHERE username=? AND password=?";
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setString(1, username);
            statement.setString(2, password);
            
            ResultSet rs = statement.executeQuery();
            if (rs.next()) {
                user = new ModelUser();
                user.setId_user(rs.getInt("id_user"));
                user.setNama(rs.getString("nama"));
                user.setUsername(rs.getString("username"));
                user.setPassword(rs.getString("password"));
            } else {
                JOptionPane.showMessageDialog(null, "Username atau Password salah!");
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return user; 
    }

    @Override
    public ModelUser getUserById(int id) {
        ModelUser user = null;
        try {
            String sql = "SELECT * FROM users WHERE id_user=?";
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setInt(1, id);
            ResultSet rs = statement.executeQuery();
            
            if (rs.next()) {
                user = new ModelUser();
                user.setId_user(rs.getInt("id_user"));
                user.setNama(rs.getString("nama"));
                user.setUsername(rs.getString("username"));
                user.setPassword(rs.getString("password"));
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return user;
    }

    @Override
    public boolean updateProfile(ModelUser user) {
        boolean isSuccess = false;
        try {
            String sql = "UPDATE users SET nama=?, username=?, password=? WHERE id_user=?";
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setString(1, user.getNama());
            statement.setString(2, user.getUsername());
            statement.setString(3, user.getPassword());
            statement.setInt(4, user.getId_user());
            statement.executeUpdate();
            isSuccess = true;
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Gagal update profil: " + ex.getMessage());
        }
        return isSuccess;
    }
}