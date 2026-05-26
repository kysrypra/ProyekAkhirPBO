package DAO;

import Model.Transaksi;
import database.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class TransaksiDAO {

    public void insert(Transaksi t) {

        try {

            Connection conn =
                    DBConnection.getConnection();

            String sql =
                    "INSERT INTO transaksi(kode_produk,nama_produk,jumlah,total) VALUES (?,?,?,?)";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setString(1,
                    t.getKodeProduk());

            ps.setString(2,
                    t.getNamaProduk());

            ps.setInt(3,
                    t.getJumlah());

            ps.setDouble(4,
                    t.getTotal());

            ps.executeUpdate();

        } catch(Exception e){

            e.printStackTrace();

        }

    }

}