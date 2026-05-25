package Controller;

import Model.Transaksi.DAOTransaksi;
import Model.Transaksi.ModelPengeluaran;
import Model.Kategori.DAOKategori;
import Model.Kategori.ModelKategori;
import View.Transaksi.PengeluaranView;
import View.Dashboard.DashboardView;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JOptionPane;

public class ControllerPengeluaran {
    private PengeluaranView view;
    private DAOTransaksi daoTransaksi;
    private DAOKategori daoKategori;
    private String namaUserAktif;

    public ControllerPengeluaran(PengeluaranView view, String namaUserAktif) {
        this.view = view;
        this.daoTransaksi = new DAOTransaksi();
        this.daoKategori = new DAOKategori();
        this.namaUserAktif = namaUserAktif;

        loadKategoriDropdown();

        this.view.getBtnSimpan().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) { simpanData(); }
        });

        this.view.getBtnKembali().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) { kembaliKeDashboard(); }
        });
    }

    private void loadKategoriDropdown() {
        view.getCbKategori().removeAllItems(); 
        List<ModelKategori> listKategori = daoKategori.getAll();
        for (ModelKategori k : listKategori) {
            if (k.getJenis().equals("Pengeluaran")) {
                view.getCbKategori().addItem(k.getIdKategori() + " - " + k.getNamaKategori());
            }
        }
    }

    private void simpanData() {
        try {
            if (view.getCbKategori().getSelectedItem() == null) {
                JOptionPane.showMessageDialog(view, "Kategori belum dipilih atau kosong!");
                return;
            }

            String selectedKategori = view.getCbKategori().getSelectedItem().toString();
            int idKategori = Integer.parseInt(selectedKategori.split(" - ")[0]);
            double nominal = Double.parseDouble(view.getTxtNominal().getText());
            String keterangan = view.getTxtKeterangan().getText();

            if (keterangan.isEmpty()) {
                JOptionPane.showMessageDialog(view, "Keterangan tidak boleh kosong!");
                return;
            }

            ModelPengeluaran pengeluaran = new ModelPengeluaran();
            pengeluaran.setIdUser(Main.Session.getIdUser()); 
            pengeluaran.setIdKategori(idKategori);
            pengeluaran.setNominal(nominal);
            pengeluaran.setKeterangan(keterangan);

            if (daoTransaksi.insertPengeluaran(pengeluaran)) {
                JOptionPane.showMessageDialog(view, "Data Pengeluaran berhasil disimpan!");
                view.getTxtNominal().setText("");
                view.getTxtKeterangan().setText("");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(view, "Nominal harus berupa angka yang valid!");
        }
    }

    private void kembaliKeDashboard() {
        view.dispose(); 
        DashboardView dashboard = new DashboardView(namaUserAktif);
        new ControllerDashboard(dashboard, namaUserAktif); 
        dashboard.setVisible(true);
    }
}