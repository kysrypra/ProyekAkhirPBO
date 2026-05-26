package Controller;

import DAO.TransaksiDAO;
import Model.Transaksi;

public class TransaksiKontrol {

    TransaksiDAO dao =
            new TransaksiDAO();

    public void tambah(Transaksi t){

        dao.insert(t);

    }

}