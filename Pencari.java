public class Pencari extends User implements Searchable {

    public Pencari(String idUser, String nama, String email, String password) {
        super(idUser, nama, email, password);
    }

    @Override
    public void tampilProfil() {
        System.out.println("[Profil Pencari] Nama: " + nama + " | Email: " + email);
    }

    @Override
    public void cariKost(String keyword) {
        System.out.println(nama + " sedang mencari kost dengan kata kunci: '" + keyword + "'...");
        // Logika pencarian sesungguhnya akan melibatkan List/Database
    }
}