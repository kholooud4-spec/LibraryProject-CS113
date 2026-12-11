package libraryproject;
public abstract class LibraryItem {
    private int id;
    private String title;
    private boolean available;

    public LibraryItem() {
        this.id = 0;
        this.title = "Untitled";
        this.available = true;
    }

    public LibraryItem(int id, String title, boolean available) {
        this.id = id;
        this.title = title;
        this.available = available;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public abstract String getItemType();

    @Override
    public String toString() {
        return "[" + getItemType() + " #" + id + "] " + title +
               " | Available: " + (available ? "Yes" : "No");
    }
}
