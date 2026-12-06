public class Loan {
    private String memberId;
    private String itemId;

    public Loan(String memberId, String itemId) {
        this.memberId = memberId;
        this.itemId = itemId;
    }

    public String getMemberId() {
        return memberId;
    }

    public void setMemberId(String memberId) {
        this.memberId = memberId;
    }

    public String getItemId() {
        return itemId;
    }

    public void setItemId(String itemId) {
        this.itemId = itemId;
    }
}
