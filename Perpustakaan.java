import java.util.ArrayList;

public class Perpustakaan {
    private ArrayList<Item> daftarItem = new ArrayList<>();

    public void tambahItem(Item item) {
        daftarItem.add(item);
    }

    public void tampilkanSemuaItem() {
        for (Item item : daftarItem) {
            item.tampilInfo();
        }
    }
}