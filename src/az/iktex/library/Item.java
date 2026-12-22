package az.iktex.library;

public abstract class Item {

    private final String title;
    private final int id;
    private boolean isAvailable = true;

    protected Item(String title, int id) {
        this.title = title;
        this.id = id;
    }

    public abstract void displayInfo();

    public void checkOut() {
        if (!isAvailable) {
            System.out.println("\"" + title + "\" is already checked out.");
            return;
        }
        isAvailable = false;
        System.out.println("\"" + title + "\" checked out.");
    }

    public void returnItem() {
        if (isAvailable) {
            System.out.println("\"" + title + "\" was not checked out.");
            return;
        }
        isAvailable = true;
        System.out.println("\"" + title + "\" returned.");
    }

    public String getTitle() {
        return title;
    }

    public int getId() {
        return id;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    // alt siniflər displayInfo-da istifadə edir
    protected String getStatus() {
        return isAvailable ? "available" : "checked out";
    }
}
