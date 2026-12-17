
import java.util.ArrayList;
import java.util.List;

public class LibraryManager {

    private ArrayList<LibraryItem> items = new ArrayList<>();


    public void addItem(LibraryItem item) {
        items.add(item);
    }

    // Get All Items
    public List<LibraryItem> getItems() {
        return new ArrayList<>(items);
    }


    public boolean borrowItem(LibraryItem item) {

        if (item == null || item.isBorrowed()) {
            return false;
        }

        item.setBorrowed(true);

        return true;
    }


    public boolean returnItem(LibraryItem item) {

        if (item == null || !item.isBorrowed()) {
            return false;
        }

        item.setBorrowed(false);

        return true;
    }
}
