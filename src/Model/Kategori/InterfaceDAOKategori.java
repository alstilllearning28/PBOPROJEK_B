/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Model.Kategori;

import java.util.List;

public interface InterfaceDAOKategori {
    public boolean insert(ModelKategori kategori);
    public boolean update(ModelKategori kategori);
    public boolean delete(int idKategori);
    public List<ModelKategori> getAll();
}
