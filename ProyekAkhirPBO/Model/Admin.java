package Model;

// INHERITANCE : Admin mewarisi User
public class Admin extends User {

    // ENCAPSULATION : atribut private
    private String username;
    private String password;

    public Admin(int id, String username, String password, String nama) {
        super(id, nama);   // panggil constructor parent
        this.username = username;
        this.password = password;
    }

    // Getter → encapsulation
    public String getUsername() { return username; }
    public String getPassword() { return password; }

    // IMPLEMENTASI method abstract dari User (Polymorphism)
    @Override
    public String getRole() {
        return "Administrator";
    }
}