public class Pembayaran {
    private Pemesanan pemesanan;
    private double totalBayar;

    public Pembayaran(Pemesanan pemesanan) {
        this.pemesanan = pemesanan;
        this.totalBayar = pemesanan.hitungTotalBiaya();
    }

    public void bayar(double jumlahUang) {
        System.out.println("\n--- Proses Pembayaran ---");
        System.out.println("Total Tagihan : Rp " + totalBayar);
        System.out.println("Uang Dibayar  : Rp " + jumlahUang);
        
        if(jumlahUang >= totalBayar) {
            System.out.println("Status: PEMBAYARAN BERHASIL. Kembalian: Rp " + (jumlahUang - totalBayar));
        } else {
            System.out.println("Status: PEMBAYARAN GAGAL. Uang kurang Rp " + (totalBayar - jumlahUang));
        }
    }
}