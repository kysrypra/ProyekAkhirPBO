package Controller;

import DAO.ProdukDAO;
import Model.Produk;

import java.util.ArrayList;

public class ProdukKontrol {

    ProdukDAO dao =
            new ProdukDAO();

    public void tambah(Produk p) {
        dao.insert(p);
    }

    public ArrayList<Produk> tampil() {
        return dao.getAll();
    }

    public void edit(Produk p) {
        dao.update(p);
    }

    public void hapus(String kode) {
        dao.delete(kode);
    }
    
    public Produk cari(String kode){

    return dao.cariByKode(kode);

}

}