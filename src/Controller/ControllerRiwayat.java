package Controller;

import Model.Transaksi.DAOTransaksi;
import Model.Transaksi.ModelRiwayat;
import Model.Transaksi.ModelTableRiwayat;
import View.Transaksi.RiwayatView;
import View.Dashboard.DashboardView;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class ControllerRiwayat {
    private RiwayatView view;
    private DAOTransaksi daoTransaksi;
    private String namaUserAktif;

    public ControllerRiwayat(RiwayatView view, String namaUserAktif) {
        this.view = view;
        this.daoTransaksi = new DAOTransaksi();
        this.namaUserAktif = namaUserAktif;

        loadDataTabel();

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

    private void loadDataTabel() {
        int userId = Main.Session.getIdUser(); 
        List<ModelRiwayat> listRiwayat = daoTransaksi.getAllRiwayat(userId);
        ModelTableRiwayat modelTable = new ModelTableRiwayat(listRiwayat);
        view.getTabelRiwayat().setModel(modelTable);
    }
}