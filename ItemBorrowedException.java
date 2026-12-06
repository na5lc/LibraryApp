public class ItemBorrowedException extends LibraryException {
    public ItemBorrowedException(String id) {
        super("Item is already borrowed: " + id);
    }
}
