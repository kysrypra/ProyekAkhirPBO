package Model;

// ABSTRACT CLASS : konsep Abstraction (tidak bisa diinstansiasi langsung)
public abstract class User {
    protected int id;
    protected String nama;

    public User(int id, String nama) {
        this.id = id;
        this.nama = nama;
    }

    public int getId() { return id; }
    public String getNama() { return nama; }

    // Method abstract → harus diimplementasikan oleh subclass (Polymorphism)
    public abstract String getRole();
}