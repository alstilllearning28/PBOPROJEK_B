/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.Kategori;

import javax.swing.table.AbstractTableModel;
import java.util.List;

public class ModelTableKategori extends AbstractTableModel {
    private List<ModelKategori> listKategori;
    private final String[] namaKolom = {"ID Kategori", "Nama Kategori", "Jenis"};

    public ModelTableKategori(List<ModelKategori> listKategori) {
        this.listKategori = listKategori;
    }

    @Override
    public int getRowCount() {
        return listKategori.size();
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
        ModelKategori kategori = listKategori.get(rowIndex);
        switch (columnIndex) {
            case 0: return kategori.getIdKategori();
            case 1: return kategori.getNamaKategori();
            case 2: return kategori.getJenis();
            default: return null;
        }
    }
}