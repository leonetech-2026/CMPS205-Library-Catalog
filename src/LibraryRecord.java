
public class LibraryRecord {

    private final String id;
    private String title;
    private String creator;
    private String category;
    private int year;

    public LibraryRecord(String id, String title,
                         String creator, String category,
                         int year) {

        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException(
                    "Record ID cannot be empty."
            );
        }

        this.id = id;
        update(title, creator, category, year);
    }

    public void update(String title, String creator,
                       String category, int year) {

        if (title == null || title.isBlank()
                || creator == null || creator.isBlank()
                || category == null || category.isBlank()
                || year <= 0) {
            throw new IllegalArgumentException(
                    "Invalid library record details."
            );
        }

        this.title = title;
        this.creator = creator;
        this.category = category;
        this.year = year;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getCreator() {
        return creator;
    }

    public String getCategory() {
        return category;
    }

    public int getYear() {
        return year;
    }

    @Override
    public String toString() {
        return id + " | " + title + " | "
                + creator + " | " + category
                + " | " + year;
    }
}
