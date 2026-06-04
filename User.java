// Interface untuk Pencari Kost
public interface Searchable {
    void cariKost(String keyword);
}

// Interface untuk Pemilik Kost
public interface Manageable {
    void tambahKost(Kost kost);
    void editKost(Kost kost);
    void hapusKost(Kost kost);
}