import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

public class FileStorage implements Storage {
    private String itemsFile = "items.txt";
    private String membersFile = "members.txt";
    private String loansFile = "loans.txt";

    public void saveItems(ArrayList<Item> items) throws IOException {
        PrintWriter writer = new PrintWriter(new FileWriter(itemsFile));
        for (Item item : items) {
            writer.println(item.toFileLine());
        }
        writer.close();
    }

    public ArrayList<Item> loadItems() throws IOException {
        ArrayList<Item> items = new ArrayList<>();
        File file = new File(itemsFile);
        if (!file.exists()) {
            return items;
        }
        BufferedReader reader = new BufferedReader(new FileReader(file));
        String line = reader.readLine();
        while (line != null) {
            String[] parts = line.split(",");
            if (parts.length == 5) {
                Item item;
                if (parts[0].equals("Book")) {
                    item = new Book(parts[1], parts[2], parts[3]);
                } else {
                    item = new Magazine(parts[1], parts[2], parts[3]);
                }
                item.setBorrowed(Boolean.parseBoolean(parts[4]));
                items.add(item);
            }
            line = reader.readLine();
        }
        reader.close();
        return items;
    }

    public void saveMembers(ArrayList<Member> members) throws IOException {
        PrintWriter writer = new PrintWriter(new FileWriter(membersFile));
        for (Member member : members) {
            writer.println(member.getId() + "," + member.getName());
        }
        writer.close();
    }

    public ArrayList<Member> loadMembers() throws IOException {
        ArrayList<Member> members = new ArrayList<>();
        File file = new File(membersFile);
        if (!file.exists()) {
            return members;
        }
        BufferedReader reader = new BufferedReader(new FileReader(file));
        String line = reader.readLine();
        while (line != null) {
            String[] parts = line.split(",");
            if (parts.length == 2) {
                members.add(new Member(parts[0], parts[1]));
            }
            line = reader.readLine();
        }
        reader.close();
        return members;
    }

    public void saveLoans(ArrayList<Loan> loans) throws IOException {
        PrintWriter writer = new PrintWriter(new FileWriter(loansFile));
        for (Loan loan : loans) {
            writer.println(loan.getMemberId() + "," + loan.getItemId());
        }
        writer.close();
    }

    public ArrayList<Loan> loadLoans() throws IOException {
        ArrayList<Loan> loans = new ArrayList<>();
        File file = new File(loansFile);
        if (!file.exists()) {
            return loans;
        }
        BufferedReader reader = new BufferedReader(new FileReader(file));
        String line = reader.readLine();
        while (line != null) {
            String[] parts = line.split(",");
            if (parts.length == 2) {
                loans.add(new Loan(parts[0], parts[1]));
            }
            line = reader.readLine();
        }
        reader.close();
        return loans;
    }
}
