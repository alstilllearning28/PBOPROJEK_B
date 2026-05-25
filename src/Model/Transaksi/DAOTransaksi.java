/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.Transaksi;

import Model.Connector;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class DAOTransaksi implements InterfaceDAOTransaksi {
    Connection connection;
    
    public DAOTransaksi() {
        connection = Connector.getConnection();
    }

    @Override
    public boolean insertPemasukan(ModelPemasukan pemasukan) {
        boolean isSuccess = false;
        try {
            String sql = "INSERT INTO transaksi (id_user, id_kategori, jenis, tanggal, nominal, keterangan) VALUES (?, ?, ?, CURDATE(), ?, ?)";
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setInt(1, pemasukan.getIdUser());
            statement.setInt(2, pemasukan.getIdKategori()); 
            statement.setString(3, pemasukan.getJenisTransaksi()); 
            statement.setDouble(4, pemasukan.getNominal());
            statement.setString(5, pemasukan.getKeterangan());
            statement.executeUpdate();
            isSuccess = true;
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Gagal simpan: " + ex.getMessage());
        }
        return isSuccess;
    }

    @Override
    public boolean insertPengeluaran(ModelPengeluaran pengeluaran) {
        boolean isSuccess = false;
        try {
            String sql = "INSERT INTO transaksi (id_user, id_kategori, jenis, tanggal, nominal, keterangan) VALUES (?, ?, ?, CURDATE(), ?, ?)";
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setInt(1, pengeluaran.getIdUser());
            statement.setInt(2, pengeluaran.getIdKategori()); 
            statement.setString(3, pengeluaran.getJenisTransaksi()); 
            statement.setDouble(4, pengeluaran.getNominal());
            statement.setString(5, pengeluaran.getKeterangan());
            statement.executeUpdate();
            isSuccess = true;
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Gagal simpan: " + ex.getMessage());
        }
        return isSuccess;
    }

    @Override
    public List<ModelRiwayat> getAllRiwayat(int idUser) {
        List<ModelRiwayat> listRiwayat = new ArrayList<>();
        try {
            String sql = "SELECT t.tanggal, k.nama_kategori, t.jenis, t.nominal, t.keterangan " +
                         "FROM transaksi t JOIN kategori k ON t.id_kategori = k.id_kategori " +
                         "WHERE t.id_user = ? ORDER BY t.tanggal DESC";
            
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setInt(1, idUser);
            ResultSet rs = statement.executeQuery();
            
            while (rs.next()) {
                ModelRiwayat r = new ModelRiwayat();
                r.setTanggal(rs.getString("tanggal"));
                r.setNamaKategori(rs.getString("nama_kategori"));
                r.setJenis(rs.getString("jenis"));
                r.setNominal(rs.getDouble("nominal"));
                r.setKeterangan(rs.getString("keterangan"));
                listRiwayat.add(r);
            }
        } catch (SQLException ex) { ex.printStackTrace(); }
        return listRiwayat;
    }

    @Override
    public double getTotalPemasukan(int idUser) {
        double total = 0;
        try {
            String sql = "SELECT SUM(nominal) as total FROM transaksi WHERE jenis = 'Pemasukan' AND id_user = ?";
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setInt(1, idUser);
            ResultSet rs = statement.executeQuery();
            if (rs.next()) { total = rs.getDouble("total"); }
        } catch (SQLException ex) { ex.printStackTrace(); }
        return total;
    }

    @Override
    public double getTotalPengeluaran(int idUser) {
        double total = 0;
        try {
            String sql = "SELECT SUM(nominal) as total FROM transaksi WHERE jenis = 'Pengeluaran' AND id_user = ?";
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setInt(1, idUser);
            ResultSet rs = statement.executeQuery();
            if (rs.next()) { total = rs.getDouble("total"); }
        } catch (SQLException ex) { ex.printStackTrace(); }
        return total;
    }
}