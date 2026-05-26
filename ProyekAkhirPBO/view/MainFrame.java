package view;

import Controller.ProdukKontrol;
import Model.Produk;
import Controller.TransaksiKontrol;
import Model.Transaksi;
import view.TransaksiFrame;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class MainFrame extends JFrame {

    JTextField tfKode = new JTextField();
    JTextField tfNama = new JTextField();
    JTextField tfKategori = new JTextField();
    JTextField tfHarga = new JTextField();
    JTextField tfStok = new JTextField();
   
    
    JButton btnTambah = new JButton("Tambah");
    JButton btnUpdate = new JButton("Update");
    JButton btnDelete = new JButton("Delete");
    JButton btnCari = new JButton("Cari");
    JButton btnTransaksi = new JButton("Transaksi");

    JTable table;
    DefaultTableModel tableModel;

    ProdukKontrol controller =
            new ProdukKontrol();
    
    TransaksiKontrol transaksiController =
        new TransaksiKontrol();

    public MainFrame() {

        setTitle("Inventory Thrift Shop");
        setSize(950, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLayout(new BorderLayout());

        // ================= HEADER =================
        JLabel title = new JLabel(
                "SISTEM INVENTORY THRIFT SHOP",
                JLabel.CENTER
        );

        title.setFont(
                new Font("Arial", Font.BOLD, 24)
        );

        title.setBorder(
                new EmptyBorder(15,10,15,10)
        );

        add(title, BorderLayout.NORTH);

        // ================= FORM =================
        JPanel centerPanel =
                new JPanel(new BorderLayout());

        JPanel formPanel =
                new JPanel(new GridLayout(5,2,10,10));

        formPanel.setBorder(
                new TitledBorder("Input Produk")
        );

        formPanel.add(new JLabel("Kode Produk"));
        formPanel.add(tfKode);

        formPanel.add(new JLabel("Nama Produk"));
        formPanel.add(tfNama);

        formPanel.add(new JLabel("Kategori"));
        formPanel.add(tfKategori);

        formPanel.add(new JLabel("Harga"));
        formPanel.add(tfHarga);

        formPanel.add(new JLabel("Stok"));
        formPanel.add(tfStok);
        
        

        // ================= BUTTON =================
        JPanel buttonPanel =
                new JPanel(new GridLayout(6,2,10,10));

        buttonPanel.setBorder(
                new EmptyBorder(20,20,20,20)
        );

        buttonPanel.add(btnTambah);
        buttonPanel.add(btnCari);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnTransaksi);
        
        centerPanel.add(
                formPanel,
                BorderLayout.CENTER
        );

        centerPanel.add(
                buttonPanel,
                BorderLayout.EAST
        );

        add(centerPanel, BorderLayout.CENTER);

        // ================= TABLE =================
        String[] kolom = {
                "Kode",
                "Nama",
                "Kategori",
                "Harga",
                "Stok"
        };

        tableModel =
                new DefaultTableModel(
                        kolom,0
                );

        table =
                new JTable(tableModel);

        table.setRowHeight(25);

        JScrollPane scroll =
                new JScrollPane(table);

        scroll.setBorder(
                new TitledBorder("Data Inventory")
        );

        scroll.setPreferredSize(
                new Dimension(900,250)
        );

        add(scroll, BorderLayout.SOUTH);

        // ================= EVENT =================

        btnTambah.addActionListener(e -> {

    try {

        if(tfKode.getText().trim().isEmpty() ||
           tfNama.getText().trim().isEmpty() ||
           tfKategori.getText().trim().isEmpty() ||
           tfHarga.getText().trim().isEmpty() ||
           tfStok.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    null,
                    "Semua field harus diisi!"
            );

            return;
        }

        Produk p = ambilInput();

        controller.tambah(p);

        JOptionPane.showMessageDialog(
                null,
                "Data berhasil ditambahkan"
        );

        tampilData();
        clearForm();

    } catch(NumberFormatException ex){

        JOptionPane.showMessageDialog(
                null,
                "Harga dan stok harus berupa angka!"
        );

    } catch(Exception ex){

        JOptionPane.showMessageDialog(
                null,
                "Gagal menambah data!"
        );

    }

});
        
        btnCari.addActionListener(e -> {

    try {

        if(tfKode.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    null,
                    "Masukkan kode produk!"
            );

            return;
        }

        Produk p =
                controller.cari(
                        tfKode.getText()
                );

        if(p != null){

            tfNama.setText(
                    p.getNama()
            );

            tfKategori.setText(
                    p.getKategori()
            );

            tfHarga.setText(
                    String.valueOf(
                            p.getHarga()
                    )
            );

            tfStok.setText(
                    String.valueOf(
                            p.getStok()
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
                "Terjadi error saat mencari data"
        );

    }

});


        btnUpdate.addActionListener(e -> {

    try {

        if(tfKode.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    null,
                    "Masukkan kode produk dulu!"
            );

            return;
        }

        Produk p = ambilInput();

        controller.edit(p);

        JOptionPane.showMessageDialog(
                null,
                "Data berhasil diupdate"
        );

        tampilData();
        clearForm();

    } catch(NumberFormatException ex){

        JOptionPane.showMessageDialog(
                null,
                "Harga dan stok harus angka!"
        );

    } catch(Exception ex){

        JOptionPane.showMessageDialog(
                null,
                "Gagal update data"
        );

    }

});

        btnDelete.addActionListener(e -> {

    try {

        if(tfKode.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    null,
                    "Masukkan kode produk!"
            );

            return;
        }

        int confirm =
                JOptionPane.showConfirmDialog(
                        null,
                        "Yakin hapus data?",
                        "Konfirmasi",
                        JOptionPane.YES_NO_OPTION
                );

        if(confirm == JOptionPane.YES_OPTION){

            controller.hapus(
                    tfKode.getText()
            );

            JOptionPane.showMessageDialog(
                    null,
                    "Data berhasil dihapus"
            );

            tampilData();
            clearForm();

        }

    } catch(Exception ex){

        JOptionPane.showMessageDialog(
                null,
                "Gagal menghapus data"
        );

    }

});
        
        btnTransaksi.addActionListener(e -> {

    new TransaksiFrame();

});

    


        table.getSelectionModel()
                .addListSelectionListener(e -> {

                    int row =
                            table.getSelectedRow();

                    if(row != -1){

                        tfKode.setText(
                                tableModel.getValueAt(row,0).toString()
                        );

                        tfNama.setText(
                                tableModel.getValueAt(row,1).toString()
                        );

                        tfKategori.setText(
                                tableModel.getValueAt(row,2).toString()
                        );

                        tfHarga.setText(
                                tableModel.getValueAt(row,3).toString()
                        );

                        tfStok.setText(
                                tableModel.getValueAt(row,4).toString()
                        );

                    }

                });

        tampilData();

        setVisible(true);

    }


    private Produk ambilInput(){

        return new Produk(
                tfKode.getText(),
                tfNama.getText(),
                tfKategori.getText(),
                Double.parseDouble(tfHarga.getText()),
                Integer.parseInt(tfStok.getText())
        );

    }


    private void tampilData(){

        tableModel.setRowCount(0);

        ArrayList<Produk> list =
                controller.tampil();

        for(Produk p : list){

            Object[] row = {

                    p.getKode(),
                    p.getNama(),
                    p.getKategori(),
                    p.getHarga(),
                    p.getStok()

            };

            tableModel.addRow(row);

        }

    }


    private void clearForm(){

        tfKode.setText("");
        tfNama.setText("");
        tfKategori.setText("");
        tfHarga.setText("");
        tfStok.setText("");

    }

}