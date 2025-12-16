public class Majalah extends Item {
    private int edisi;

    public Majalah(String idItem, String judul, boolean tersedia, int edisi) {
        super(idItem, judul, tersedia);
        this.edisi = edisi;
    }

    @Override
    public void tampilInfo() {
        super.tampilInfo();
        System.out.println("Edisi: " + edisi);
        System.out.println("----------------------");
    }
}