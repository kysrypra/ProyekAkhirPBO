package DAO;

import database.DBConnection;
import Model.Produk;

import java.sql.*;
import java.util.ArrayList;

public class ProdukDAO {

    // CREATE
    public void insert(Produk p) {

        try {

            Connection conn = DBConnection.getConnection();

            String sql =
                    "INSERT INTO produk VALUES (?,?,?,?,?)";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setString(1, p.getKode());
            ps.setString(2, p.getNama());
            ps.setString(3, p.getKategori());
            ps.setDouble(4, p.getHarga());
            ps.setInt(5, p.getStok());

            ps.executeUpdate();

        } catch(Exception e){
            e.printStackTrace();
        }

    }


    // READ
    public ArrayList<Produk> getAll() {

        ArrayList<Produk> list =
                new ArrayList<>();

        try {

            Connection conn = DBConnection.getConnection();

            String sql =
                    "SELECT * FROM produk";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ResultSet rs =
                    ps.executeQuery();

            while(rs.next()) {

                Produk p = new Produk(
                        rs.getString("kode"),
                        rs.getString("nama"),
                        rs.getString("kategori"),
                        rs.getDouble("harga"),
                        rs.getInt("stok")
                );

                list.add(p);

            }

        } catch(Exception e){
            e.printStackTrace();
        }

        return list;

    }


    // UPDATE
    public void update(Produk p) {

        try {

            Connection conn = DBConnection.getConnection();

            String sql =
                    "UPDATE product SET nama=?, kategori=?, harga=?, stok=? WHERE kode=?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setString(1, p.getNama());
            ps.setString(2, p.getKategori());
            ps.setDouble(3, p.getHarga());
            ps.setInt(4, p.getStok());
            ps.setString(5, p.getKode());

            ps.executeUpdate();

        } catch(Exception e){
            e.printStackTrace();
        }

    }


    // DELETE
    public void delete(String kode) {

        try {

            Connection conn = DBConnection.getConnection();

            String sql =
                    "DELETE FROM produk WHERE kode=?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setString(1, kode);

            ps.executeUpdate();

        } catch(Exception e){
            e.printStackTrace();
        }

    }
    
    public Produk cariByKode(String kode) {

    try {

        Connection conn =
                DBConnection.getConnection();

        String sql =
                "SELECT * FROM produk WHERE kode=?";

        PreparedStatement ps =
                conn.prepareStatement(sql);

        ps.setString(1, kode);

        ResultSet rs =
                ps.executeQuery();

        if(rs.next()) {

            return new Produk(

                    rs.getString("kode"),
                    rs.getString("nama"),
                    rs.getString("kategori"),
                    rs.getDouble("harga"),
                    rs.getInt("stok")

            );

        }

    } catch(Exception e){
        e.printStackTrace();
    }

    return null;

}

}