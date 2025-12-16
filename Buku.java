public class Buku extends Item {
    private String penulis;

    public Buku(String idItem, String judul, boolean tersedia, String penulis) {
        super(idItem, judul, tersedia);
        this.penulis = penulis;
    }

    @Override
    public void tampilInfo() {
        super.tampilInfo();
        System.out.println("Penulis: " + penulis);
        System.out.println("----------------------");
    }
}