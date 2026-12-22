package az.iktex.library;

import java.util.Locale;

public class Library {

    private final Item[] items = new Item[10];
    private int count = 0; // növbəti boş yerin indeksi

    public void addItem(Item item) {
        if (item.getTitle().trim().length() == 0) {
            System.out.println("Title can not be empty, item skipped.");
            return;
        }
        if (count == items.length) {
            System.out.println("Library is full.");
            return;
        }
        if (findById(item.getId()) != null) {
            System.out.println("Item with id " + item.getId() + " already exists.");
            return;
        }
        items[count] = item;
        count++;
        System.out.println("\"" + item.getTitle() + "\" added.");
    }

    public void showAllItems() {
        if (count == 0) {
            System.out.println("Library is empty.");
            return;
        }
        // items.length yox, count: qalan yerlər null-dur
        for (int i = 0; i < count; i++) {
            items[i].displayInfo();
        }
    }

    public void checkOutItem(int id) {
        Item item = findById(id);
        if (item == null) {
            System.out.println("Item not found: " + id);
            return;
        }
        item.checkOut();
    }

    public void returnItem(int id) {
        Item item = findById(id);
        if (item == null) {
            System.out.println("Item not found: " + id);
            return;
        }
        item.returnItem();
    }

    public void searchByTitle(String keyword) {
        // Locale.ROOT: azərbaycanca kompüterdə "I" hərfi "ı" olur və axtarış düz işləmir
        String text = keyword.trim().toLowerCase(Locale.ROOT);
        if (text.length() == 0) {
            System.out.println("Keyword can not be empty.");
            return;
        }
        boolean found = false;
        for (int i = 0; i < count; i++) {
            if (items[i].getTitle().toLowerCase(Locale.ROOT).contains(text)) {
                items[i].displayInfo();
                found = true;
            }
        }
        if (!found) {
            System.out.println("Nothing found for \"" + keyword.trim() + "\".");
        }
    }

    // Tapılmasa, null qaytarır
    private Item findById(int id) {
        for (int i = 0; i < count; i++) {
            if (items[i].getId() == id) {
                return items[i];
            }
        }
        return null;
    }
}
