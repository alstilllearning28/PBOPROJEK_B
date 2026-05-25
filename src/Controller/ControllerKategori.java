/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Model.Kategori.DAOKategori;
import Model.Kategori.ModelKategori;
import Model.Kategori.ModelTableKategori;
import View.Kategori.KategoriView;
import View.Dashboard.DashboardView;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;
import javax.swing.JOptionPane;

public class ControllerKategori {
    private KategoriView view;
    private DAOKategori daoKategori;
    private String namaUserAktif;

    public ControllerKategori(KategoriView view, String namaUserAktif) {
        this.view = view;
        this.daoKategori = new DAOKategori();
        this.namaUserAktif = namaUserAktif;

        loadTable(); 

        this.view.getTabelKategori().addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int row = view.getTabelKategori().getSelectedRow();
                if (row != -1) {
                    view.getTxtIdKategori().setText(view.getTabelKategori().getValueAt(row, 0).toString());
                    view.getTxtNamaKategori().setText(view.getTabelKategori().getValueAt(row, 1).toString());
                    view.getCbJenis().setSelectedItem(view.getTabelKategori().getValueAt(row, 2).toString());
                }
            }
        });

        // Event Tombol Tambah
        this.view.getBtnTambah().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                insertData();
            }
        });

        // Event Tombol Ubah
        this.view.getBtnUbah().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateData();
            }
        });

        // Event Tombol Hapus
        this.view.getBtnHapus().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteData();
            }
        });

        // Event Tombol Bersihkan
        this.view.getBtnBersihkan().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                bersihkanForm();
            }
        });

        // Event Tombol Kembali
        this.view.getBtnKembali().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                view.dispose();
                DashboardView dashboard = new DashboardView(namaUserAktif);
                new ControllerDashboard(dashboard, namaUserAktif);
                dashboard.setVisible(true);
            }
        });
    }

    private void loadTable() {
        List<ModelKategori> list = daoKategori.getAll();
        ModelTableKategori modelTable = new ModelTableKategori(list);
        view.getTabelKategori().setModel(modelTable);
    }

    private void bersihkanForm() {
        view.getTxtIdKategori().setText("");
        view.getTxtNamaKategori().setText("");
        view.getCbJenis().setSelectedIndex(0);
    }

    private void insertData() {
        String nama = view.getTxtNamaKategori().getText();
        String jenis = view.getCbJenis().getSelectedItem().toString();

        if (nama.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Nama kategori tidak boleh kosong!");
            return;
        }

        ModelKategori k = new ModelKategori();
        k.setNamaKategori(nama);
        k.setJenis(jenis);

        if (daoKategori.insert(k)) {
            JOptionPane.showMessageDialog(view, "Kategori berhasil ditambahkan!");
            bersihkanForm();
            loadTable(); 
        }
    }

    private void updateData() {
        String idStr = view.getTxtIdKategori().getText();
        String nama = view.getTxtNamaKategori().getText();
        String jenis = view.getCbJenis().getSelectedItem().toString();

        if (idStr.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Pilih data di tabel terlebih dahulu untuk diubah!");
            return;
        }

        ModelKategori k = new ModelKategori();
        k.setIdKategori(Integer.parseInt(idStr));
        k.setNamaKategori(nama);
        k.setJenis(jenis);

        if (daoKategori.update(k)) {
            JOptionPane.showMessageDialog(view, "Kategori berhasil diubah!");
            bersihkanForm();
            loadTable();
        }
    }

    private void deleteData() {
        String idStr = view.getTxtIdKategori().getText();

        if (idStr.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Pilih data di tabel terlebih dahulu untuk dihapus!");
            return;
        }

        int konfirmasi = JOptionPane.showConfirmDialog(view, "Yakin ingin menghapus kategori ini?", "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
        
        if (konfirmasi == JOptionPane.YES_OPTION) {
            int id = Integer.parseInt(idStr);
            if (daoKategori.delete(id)) {
                JOptionPane.showMessageDialog(view, "Kategori berhasil dihapus!");
                bersihkanForm();
                loadTable();
            }
        }
    }
}