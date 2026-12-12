
import java.util.ArrayList;
import java.util.List;
public class Diary {

    private final String username;
    private final String password;
    private boolean isLocked = true;
    private List<Entry> entries =new ArrayList<>();
    private int nextEntryId = 1;




    public Diary(String username, String password) {
        this.username = username;
        this.password = password;

    }

    public boolean isLocked() {
        return isLocked;

    }


    public void unLockDiary(String password) {
        if (password.equals(this.password)) {
            isLocked = false;
        }


    }

    public void lockDiary() {
        isLocked = true;
    }

    public void createEntry(String title, String body) {
       if (isLocked) {
           throw new IllegalStateException("Diary is already locked");
       }
       Entry entry = new Entry(nextEntryId, title, body);
       entries.add(entry);
       nextEntryId++;
    }

    public Entry findEntryById(int id) {
        if(isLocked) {
            throw new IllegalStateException("Diary is already locked");

        }

        for (Entry entry : entries) {

            if (entry.getId() == id) {
                return entry;
            }
        }
       throw new IllegalArgumentException("No entry found with ID" + id);
    }

    public void updateEntry(int id, String title, String body) {
      Entry entry = findEntryById(id);
      entry.update(title, body);

    }

    public void deleteEntry(int i) {
        Entry entry = findEntryById(i);
        entries.remove(entry);
    }
}
