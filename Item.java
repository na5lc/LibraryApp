public abstract class Item {
    private String id;
    private String title;
    private boolean borrowed;

    public Item(String id, String title) {
        this.id = id;
        this.title = title;
        this.borrowed = false;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public boolean isBorrowed() {
        return borrowed;
    }

    public void setBorrowed(boolean borrowed) {
        this.borrowed = borrowed;
    }

    public abstract int getLoanDays();

    public abstract String getDetails();

    public abstract String toFileLine();

    public String toString() {
        String status = "Available";
        if (borrowed) {
            status = "Borrowed";
        }
        return id + " | " + getDetails() + " | Loan days: " + getLoanDays() + " | " + status;
    }
}
