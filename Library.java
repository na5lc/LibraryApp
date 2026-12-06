import java.io.IOException;
import java.util.ArrayList;

public class Library {
    private ArrayList<Item> items = new ArrayList<>();
    private ArrayList<Member> members = new ArrayList<>();
    private ArrayList<Loan> loans = new ArrayList<>();
    private Storage storage;

    public Library(Storage storage) {
        this.storage = storage;
    }

    public void loadData() throws LibraryException {
        try {
            items = storage.loadItems();
            members = storage.loadMembers();
            loans = storage.loadLoans();
        } catch (IOException e) {
            throw new LibraryException("Could not read the data files");
        }
    }

    private void saveData() throws LibraryException {
        try {
            storage.saveItems(items);
            storage.saveMembers(members);
            storage.saveLoans(loans);
        } catch (IOException e) {
            throw new LibraryException("Could not save the data files");
        }
    }

    public ArrayList<Item> getItems() {
        return items;
    }

    public ArrayList<Member> getMembers() {
        return members;
    }

    public ArrayList<Loan> getLoans() {
        return loans;
    }

    public Item findItem(String id) throws ItemNotFoundException {
        for (Item item : items) {
            if (item.getId().equals(id)) {
                return item;
            }
        }
        throw new ItemNotFoundException(id);
    }

    public Member findMember(String id) throws LibraryException {
        for (Member member : members) {
            if (member.getId().equals(id)) {
                return member;
            }
        }
        throw new LibraryException("Member not found: " + id);
    }

    public void addItem(Item newItem) throws LibraryException {
        for (Item item : items) {
            if (item.getId().equals(newItem.getId())) {
                throw new LibraryException("Item ID already exists: " + newItem.getId());
            }
        }
        items.add(newItem);
        saveData();
    }

    public void addMember(Member newMember) throws LibraryException {
        for (Member member : members) {
            if (member.getId().equals(newMember.getId())) {
                throw new LibraryException("Member ID already exists: " + newMember.getId());
            }
        }
        members.add(newMember);
        saveData();
    }

    public void borrowItem(String memberId, String itemId) throws LibraryException {
        findMember(memberId);
        Item item = findItem(itemId);
        if (item.isBorrowed()) {
            throw new ItemBorrowedException(itemId);
        }
        item.setBorrowed(true);
        loans.add(new Loan(memberId, itemId));
        saveData();
    }

    public void returnItem(String itemId) throws LibraryException {
        Item item = findItem(itemId);
        if (!item.isBorrowed()) {
            throw new LibraryException("Item is not borrowed: " + itemId);
        }
        item.setBorrowed(false);
        for (int i = 0; i < loans.size(); i++) {
            if (loans.get(i).getItemId().equals(itemId)) {
                loans.remove(i);
                break;
            }
        }
        saveData();
    }
}
