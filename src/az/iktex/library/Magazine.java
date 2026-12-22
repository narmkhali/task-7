package az.iktex.library;

public class Magazine extends Item {

    private final int issueNumber;

    public Magazine(String title, int id, int issueNumber) {
        super(title, id);
        this.issueNumber = issueNumber;
    }

    @Override
    public void displayInfo() {
        System.out.println("[Magazine] #" + getId() + " " + getTitle()
                + ", issue: " + issueNumber + " (" + getStatus() + ")");
    }
}
