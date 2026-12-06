import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Main extends Application {
    private Library library = new Library(new FileStorage());
    private TextArea output = new TextArea();
    private Label message = new Label();
    private ComboBox<String> typeBox = new ComboBox<>();
    private TextField itemIdField = new TextField();
    private TextField titleField = new TextField();
    private TextField extraField = new TextField();
    private TextField memberIdField = new TextField();
    private TextField memberNameField = new TextField();
    private TextField borrowMemberField = new TextField();
    private TextField borrowItemField = new TextField();
    private TextField returnItemField = new TextField();

    public void start(Stage stage) {
        try {
            library.loadData();
        } catch (LibraryException e) {
            message.setText(e.getMessage());
        }

        typeBox.getItems().addAll("Book", "Magazine");
        typeBox.setValue("Book");
        itemIdField.setPromptText("Item ID");
        titleField.setPromptText("Title");
        extraField.setPromptText("Author / Issue");
        memberIdField.setPromptText("Member ID");
        memberNameField.setPromptText("Member name");
        borrowMemberField.setPromptText("Member ID");
        borrowItemField.setPromptText("Item ID");
        returnItemField.setPromptText("Item ID");
        output.setEditable(false);

        Button addItemButton = new Button("Add Item");
        addItemButton.setOnAction(e -> addItem());
        Button addMemberButton = new Button("Add Member");
        addMemberButton.setOnAction(e -> addMember());
        Button borrowButton = new Button("Borrow");
        borrowButton.setOnAction(e -> borrowItem());
        Button returnButton = new Button("Return");
        returnButton.setOnAction(e -> returnItem());

        VBox root = new VBox(10);
        root.setPadding(new Insets(10));
        root.getChildren().addAll(
                new Label("Add Item"),
                new HBox(10, typeBox, itemIdField, titleField, extraField, addItemButton),
                new Label("Add Member"),
                new HBox(10, memberIdField, memberNameField, addMemberButton),
                new Label("Borrow Item"),
                new HBox(10, borrowMemberField, borrowItemField, borrowButton),
                new Label("Return Item"),
                new HBox(10, returnItemField, returnButton),
                message,
                output);

        stage.setTitle("Library Management System");
        stage.setScene(new Scene(root, 800, 600));
        stage.show();
        showAll();
    }

    private String clean(TextField field) {
        return field.getText().trim().replace(",", "");
    }

    private void addItem() {
        String id = clean(itemIdField);
        String title = clean(titleField);
        String extra = clean(extraField);
        if (id.isEmpty() || title.isEmpty() || extra.isEmpty()) {
            message.setText("Please fill all item fields");
            return;
        }
        Item item;
        if (typeBox.getValue().equals("Book")) {
            item = new Book(id, title, extra);
        } else {
            item = new Magazine(id, title, extra);
        }
        try {
            library.addItem(item);
            message.setText("Item added");
            itemIdField.clear();
            titleField.clear();
            extraField.clear();
        } catch (LibraryException e) {
            message.setText(e.getMessage());
        }
        showAll();
    }

    private void addMember() {
        String id = clean(memberIdField);
        String name = clean(memberNameField);
        if (id.isEmpty() || name.isEmpty()) {
            message.setText("Please fill all member fields");
            return;
        }
        try {
            library.addMember(new Member(id, name));
            message.setText("Member added");
            memberIdField.clear();
            memberNameField.clear();
        } catch (LibraryException e) {
            message.setText(e.getMessage());
        }
        showAll();
    }

    private void borrowItem() {
        try {
            library.borrowItem(clean(borrowMemberField), clean(borrowItemField));
            message.setText("Item borrowed");
            borrowMemberField.clear();
            borrowItemField.clear();
        } catch (LibraryException e) {
            message.setText(e.getMessage());
        }
        showAll();
    }

    private void returnItem() {
        try {
            library.returnItem(clean(returnItemField));
            message.setText("Item returned");
            returnItemField.clear();
        } catch (LibraryException e) {
            message.setText(e.getMessage());
        }
        showAll();
    }

    private void showAll() {
        StringBuilder text = new StringBuilder();
        text.append("ITEMS\n");
        for (Item item : library.getItems()) {
            text.append(item).append("\n");
        }
        text.append("\nMEMBERS\n");
        for (Member member : library.getMembers()) {
            text.append(member.getId()).append(" - ").append(member.getName()).append("\n");
        }
        text.append("\nLOANS\n");
        for (Loan loan : library.getLoans()) {
            text.append("Member ").append(loan.getMemberId()).append(" has item ").append(loan.getItemId()).append("\n");
        }
        output.setText(text.toString());
    }

    public static void main(String[] args) {
        launch(args);
    }
}
