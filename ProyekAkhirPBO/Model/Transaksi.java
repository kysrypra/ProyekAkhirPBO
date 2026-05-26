package Model;

public class Transaksi {

    private String kodeProduk;
    private String namaProduk;
    private int jumlah;
    private double total;

    public Transaksi(String kodeProduk,
                      String namaProduk,
                      int jumlah,
                      double total) {

        this.kodeProduk = kodeProduk;
        this.namaProduk = namaProduk;
        this.jumlah = jumlah;
        this.total = total;

    }

    public String getKodeProduk() {
        return kodeProduk;
    }

    public String getNamaProduk() {
        return namaProduk;
    }

    public int getJumlah() {
        return jumlah;
    }

    public double getTotal() {
        return total;
    }

}