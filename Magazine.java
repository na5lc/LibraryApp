public class Magazine extends Item {
    private String issue;

    public Magazine(String id, String title, String issue) {
        super(id, title);
        this.issue = issue;
    }

    public String getIssue() {
        return issue;
    }

    public int getLoanDays() {
        return 7;
    }

    public String getDetails() {
        return "Magazine: " + getTitle() + " issue " + issue;
    }

    public String toFileLine() {
        return "Magazine," + getId() + "," + getTitle() + "," + issue + "," + isBorrowed();
    }
}
