public class MainAplikasi {
    public static void main(String[] args) {
        // 1. Inisialisasi User
        Pemilik pakArief = new Pemilik("O-001", "Arief Saepul", "arief@mail.com", "pass123");
        Pencari radith = new Pencari("S-001", "Muhammad Radith", "radith@mail.com", "pass456");

        pakArief.tampilProfil();
        radith.tampilProfil();
        System.out.println();

        // 2. Pemilik Menambahkan Kost
        Kost kostTelkom = new Kost("K-001", "Kost Bojongsoang Asri", "Jl. Telekomunikasi No.1", 1500000, true);
        pakArief.tambahKost(kostTelkom);
        
        // Menampilkan Info Kost
        kostTelkom.displayInfo();

        // 3. Pencari Melakukan Pencarian
        System.out.println();
        radith.cariKost("Bojongsoang");

        // 4. Proses Pemesanan
        Pemesanan pesananRadith = new Pemesanan(radith, kostTelkom, "15-04-2026", 6); // Sewa 6 Bulan
        pesananRadith.pesan();

        // 5. Proses Pembayaran
        Pembayaran bayarRadith = new Pembayaran(pesananRadith);
        bayarRadith.bayar(9000000); // Radith membayar pas 9 juta (1.5jt x 6)

        // 6. Cek Status Kost Setelah Dipesan
        System.out.println();
        kostTelkom.displayInfo(); 
        // Statusnya akan otomatis berubah menjadi "Penuh" berkat logika di class Pemesanan
    }
}