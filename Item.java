public class Item {
    private String idItem;
    private String judul;
    private boolean tersedia;

    public Item(String idItem, String judul, boolean tersedia) {
        this.idItem = idItem;
        this.judul = judul;
        this.tersedia = tersedia;
    }

    public String getIdItem() {
        return idItem;
    }

    public String getJudul() {
        return judul;
    }

    public boolean isTersedia() {
        return tersedia;
    }

    public void setTersedia(boolean tersedia) {
        this.tersedia = tersedia;
    }

    public void tampilInfo() {
        System.out.println("ID: " + idItem);
        System.out.println("Judul: " + judul);
        System.out.println("Status: " + (tersedia ? "Tersedia" : "Dipinjam"));
    }
}