public class Main {
    public static void main(String[] args) {
        Perpustakaan perpus = new Perpustakaan();

        Item buku = new Buku("B001", "Java OOP", true, "James Gosling");
        Item majalah = new Majalah("M001", "Tech Today", false, 12);
        Item dvd = new DVD("D001", "Learning Java", true, 120);

        perpus.tambahItem(buku);
        perpus.tambahItem(majalah);
        perpus.tambahItem(dvd);

        perpus.tampilkanSemuaItem();
    }
}