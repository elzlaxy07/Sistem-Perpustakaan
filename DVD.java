public class DVD extends Item {
    private int durasi;

    public DVD(String idItem, String judul, boolean tersedia, int durasi) {
        super(idItem, judul, tersedia);
        this.durasi = durasi;
    }

    @Override
    public void tampilInfo() {
        super.tampilInfo();
        System.out.println("Durasi: " + durasi + " menit");
        System.out.println("----------------------");
    }
}