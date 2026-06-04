public class Kost {
    private String idKost;
    private String namaKost;
    private String alamat;
    private double harga;
    private boolean status; // true = tersedia, false = penuh

    public Kost(String idKost, String namaKost, String alamat, double harga, boolean status) {
        this.idKost = idKost;
        this.namaKost = namaKost;
        this.alamat = alamat;
        this.harga = harga;
        this.status = status;
    }

    // Polymorphism: Display Info
    public void displayInfo() {
        System.out.println("--- Informasi Kost ---");
        System.out.println("ID Kost  : " + idKost);
        System.out.println("Nama     : " + namaKost);
        System.out.println("Alamat   : " + alamat);
        System.out.println("Harga    : Rp " + harga + "/bulan");
        System.out.println("Status   : " + (status ? "Tersedia" : "Penuh"));
    }

    // Getter & Setter (Encapsulation)
    public double getHarga() { return harga; }
    public boolean getStatus() { return status; }
    public void setStatus(boolean status) { this.status = status; }
    public String getNamaKost() { return namaKost; }
}