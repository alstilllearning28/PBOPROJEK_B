/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.Kategori;

import Model.Connector;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class DAOKategori implements InterfaceDAOKategori {
    Connection connection;

    public DAOKategori() {
        connection = Connector.getConnection();
    }

    @Override
    public boolean insert(ModelKategori kategori) {
        boolean isSuccess = false;
        try {
            String sql = "INSERT INTO kategori (nama_kategori, jenis) VALUES (?, ?)";
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setString(1, kategori.getNamaKategori());
            statement.setString(2, kategori.getJenis());
            statement.executeUpdate();
            isSuccess = true;
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Gagal simpan: " + ex.getMessage());
        }
        return isSuccess;
    }

    @Override
    public boolean update(ModelKategori kategori) {
        boolean isSuccess = false;
        try {
            String sql = "UPDATE kategori SET nama_kategori=?, jenis=? WHERE id_kategori=?";
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setString(1, kategori.getNamaKategori());
            statement.setString(2, kategori.getJenis());
            statement.setInt(3, kategori.getIdKategori());
            statement.executeUpdate();
            isSuccess = true;
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Gagal ubah: " + ex.getMessage());
        }
        return isSuccess;
    }

    @Override
    public boolean delete(int idKategori) {
        boolean isSuccess = false;
        try {
            String sql = "DELETE FROM kategori WHERE id_kategori=?";
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setInt(1, idKategori);
            statement.executeUpdate();
            isSuccess = true;
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Gagal hapus (Mungkin data sedang dipakai di transaksi): " + ex.getMessage());
        }
        return isSuccess;
    }

    @Override
    public List<ModelKategori> getAll() {
        List<ModelKategori> list = new ArrayList<>();
        try {
            String sql = "SELECT * FROM kategori";
            Statement statement = connection.createStatement();
            ResultSet rs = statement.executeQuery(sql);
            while (rs.next()) {
                ModelKategori k = new ModelKategori();
                k.setIdKategori(rs.getInt("id_kategori"));
                k.setNamaKategori(rs.getString("nama_kategori"));
                k.setJenis(rs.getString("jenis"));
                list.add(k);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return list;
    }
}
