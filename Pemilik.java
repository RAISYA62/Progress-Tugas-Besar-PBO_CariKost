public class Pemilik extends User implements Manageable {
    
    public Pemilik(String idUser, String nama, String email, String password) {
        super(idUser, nama, email, password);
    }

    @Override
    public void tampilProfil() {
        System.out.println("[Profil Pemilik] Nama: " + nama + " | Email: " + email);
    }

    @Override
    public void tambahKost(Kost kost) {
        System.out.println("Pemilik " + nama + " menambahkan kost: " + kost.getNamaKost());
    }

    @Override
    public void editKost(Kost kost) {
        System.out.println("Pemilik " + nama + " mengedit data kost: " + kost.getNamaKost());
    }

    @Override
    public void hapusKost(Kost kost) {
        System.out.println("Pemilik " + nama + " menghapus kost: " + kost.getNamaKost());
    }
}