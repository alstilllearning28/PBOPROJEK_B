package Model.Transaksi;

import java.util.List;

public interface InterfaceDAOTransaksi {
    public boolean insertPemasukan(ModelPemasukan pemasukan);
    public boolean insertPengeluaran(ModelPengeluaran pengeluaran);
    public List<ModelRiwayat> getAllRiwayat(int idUser); 
    public double getTotalPemasukan(int idUser);        
    public double getTotalPengeluaran(int idUser);      
}