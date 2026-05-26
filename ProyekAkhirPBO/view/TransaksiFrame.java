package view;

import Controller.ProdukKontrol;
import Controller.TransaksiKontrol;
import Model.Produk;
import Model.Transaksi;

import javax.swing.*;
import java.awt.*;

public class TransaksiFrame extends JFrame {

    JTextField tfKode = new JTextField();
    JTextField tfNama = new JTextField();
    JTextField tfHarga = new JTextField();
    JTextField tfStok = new JTextField();
    JTextField tfJumlah = new JTextField();

    JButton btnCari = new JButton("Cari Produk");
    JButton btnBayar = new JButton("Proses Transaksi");

    ProdukKontrol produkController =
            new ProdukKontrol();

    TransaksiKontrol transaksiController =
            new TransaksiKontrol();

    Produk produkDipilih;

    public TransaksiFrame() {

        setTitle("Halaman Transaksi");
        setSize(500,400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(7,2,10,10));

        panel.setBorder(
                BorderFactory.createEmptyBorder(
                        20,20,20,20
                )
        );

        panel.add(new JLabel("Kode Produk"));
        panel.add(tfKode);

        panel.add(new JLabel(""));
        panel.add(btnCari);

        panel.add(new JLabel("Nama Produk"));
        panel.add(tfNama);

        panel.add(new JLabel("Harga"));
        panel.add(tfHarga);

        panel.add(new JLabel("Stok"));
        panel.add(tfStok);

        panel.add(new JLabel("Jumlah Beli"));
        panel.add(tfJumlah);

        panel.add(new JLabel(""));
        panel.add(btnBayar);

        tfNama.setEditable(false);
        tfHarga.setEditable(false);
        tfStok.setEditable(false);

        add(panel);

        btnCari.addActionListener(e -> {

            try {

                produkDipilih =
                        produkController.cari(
                                tfKode.getText()
                        );

                if(produkDipilih != null){

                    tfNama.setText(
                            produkDipilih.getNama()
                    );

                    tfHarga.setText(
                            String.valueOf(
                                    produkDipilih.getHarga()
                            )
                    );

                    tfStok.setText(
                            String.valueOf(
                                    produkDipilih.getStok()
                            )
                    );

                } else {

                    JOptionPane.showMessageDialog(
                            null,
                            "Produk tidak ditemukan"
                    );

                }

            } catch(Exception ex){

                JOptionPane.showMessageDialog(
                        null,
                        "Terjadi error"
                );

            }

        });

        btnBayar.addActionListener(e -> {

            try {

                if(produkDipilih == null){

                    JOptionPane.showMessageDialog(
                            null,
                            "Cari produk terlebih dahulu"
                    );

                    return;

                }

                int jumlah =
                        Integer.parseInt(
                                tfJumlah.getText()
                        );

                if(jumlah > produkDipilih.getStok()){

                    JOptionPane.showMessageDialog(
                            null,
                            "Stok tidak cukup"
                    );

                    return;

                }

                double total =
                        jumlah *
                        produkDipilih.getHarga();

                Transaksi t =
                        new Transaksi(

                                produkDipilih.getKode(),
                                produkDipilih.getNama(),
                                jumlah,
                                total

                        );

                transaksiController.tambah(t);

                JOptionPane.showMessageDialog(
                        null,
                        "Transaksi berhasil\nTotal : Rp " + total
                );

                dispose();

            } catch(NumberFormatException ex){

                JOptionPane.showMessageDialog(
                        null,
                        "Jumlah harus angka"
                );

            } catch(Exception ex){

                JOptionPane.showMessageDialog(
                        null,
                        "Gagal transaksi"
                );

            }

        });

        setVisible(true);

    }

}