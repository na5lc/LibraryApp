import java.io.IOException;
import java.util.ArrayList;

public interface Storage {
    void saveItems(ArrayList<Item> items) throws IOException;

    ArrayList<Item> loadItems() throws IOException;

    void saveMembers(ArrayList<Member> members) throws IOException;

    ArrayList<Member> loadMembers() throws IOException;

    void saveLoans(ArrayList<Loan> loans) throws IOException;

    ArrayList<Loan> loadLoans() throws IOException;
}
