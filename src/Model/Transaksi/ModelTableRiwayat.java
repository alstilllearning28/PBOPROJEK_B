/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.Transaksi;

import javax.swing.table.AbstractTableModel;
import java.util.List;

public class ModelTableRiwayat extends AbstractTableModel {
    private List<ModelRiwayat> listRiwayat;
    private final String[] namaKolom = {"Tanggal", "Kategori", "Jenis", "Nominal", "Keterangan"};

    public ModelTableRiwayat(List<ModelRiwayat> listRiwayat) {
        this.listRiwayat = listRiwayat;
    }

    @Override
    public int getRowCount() {
        return listRiwayat.size();
    }

    @Override
    public int getColumnCount() {
        return namaKolom.length;
    }

    @Override
    public String getColumnName(int column) {
        return namaKolom[column];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        ModelRiwayat riwayat = listRiwayat.get(rowIndex);
        switch (columnIndex) {
            case 0: return riwayat.getTanggal();
            case 1: return riwayat.getNamaKategori();
            case 2: return riwayat.getJenis();
            case 3: return "Rp " + riwayat.getNominal();
            case 4: return riwayat.getKeterangan();
            default: return null;
        }
    }
}
