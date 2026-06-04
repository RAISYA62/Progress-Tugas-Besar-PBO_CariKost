public class Pemesanan {
    private Pencari pencari;
    private Kost kost;
    private String tanggalPesan;
    private int durasiSewa; // dalam bulan

    public Pemesanan(Pencari pencari, Kost kost, String tanggalPesan, int durasiSewa) {
        this.pencari = pencari;
        this.kost = kost;
        this.tanggalPesan = tanggalPesan;
        this.durasiSewa = durasiSewa;
    }

    public double hitungTotalBiaya() {
        return kost.getHarga() * durasiSewa;
    }

    public void pesan() {
        if(kost.getStatus()) {
            System.out.println("\n[Sistem] Pemesanan berhasil dibuat oleh " + pencari.getNama());
            kost.setStatus(false); // Kamar menjadi penuh setelah dipesan
        } else {
            System.out.println("\n[Sistem] Maaf, " + kost.getNamaKost() + " sedang penuh!");
        }
    }
}