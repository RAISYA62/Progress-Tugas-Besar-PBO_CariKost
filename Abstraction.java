public abstract class User {
    protected String idUser;
    protected String nama;
    protected String email;
    protected String password;

    public User(String idUser, String nama, String email, String password) {
        this.idUser = idUser;
        this.nama = nama;
        this.email = email;
        this.password = password;
    }

    // Method abstract yang wajib di-override oleh class turunan (Polymorphism)
    public abstract void tampilProfil();
    
    // Getter
    public String getNama() {
        return nama;
    }
}