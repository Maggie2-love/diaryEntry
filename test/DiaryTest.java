import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.fail;

public class DiaryTest {
    @Test
    public void testThatNewDairyIsLocked() {
        Diary diary = new Diary("maggie", "2424");
        assertTrue(diary.isLocked());

    }
    @Test
    public void testThatCorrectPasswordUnlocksDiary() {
        Diary diary = new Diary("maggie", "2424");
        diary.unLockDiary("2424");
        assertFalse(diary.isLocked());
    }
    @Test
    public void testThatWrongPasswordLeavesDiaryLocked() {
        Diary diary = new Diary("maggie", "2424");
        diary.unLockDiary("1234");
        assertTrue(diary.isLocked());
    }
    @Test
    public void testThatUnlockedDiaryCanBeLockedAgain() {
        Diary diary = new Diary("maggie", "2424");
        diary.unLockDiary("2424");

        diary.lockDiary();
        assertTrue(diary.isLocked());

    }
    @Test
    public void testThatDiaryCanAddAnEntry() {
        Diary diary = new Diary("maggie", "2424");
        diary.unLockDiary("2424");

        diary.createEntry("School", "I learnt java today");

        Entry entry = diary.findEntryById(1);
        assertEquals("School", entry.getTitle());
    }
@Test
public void testThatDiaryCanUpdateAnEntry() {
        Diary diary = new Diary("maggie", "2424");
        diary.unLockDiary("2424");
        diary.createEntry("School", "I learnt java today");

        diary.updateEntry(1, "java class", "I practiced using lists");

        Entry entry = diary.findEntryById(1);
        assertEquals("java class", entry.getTitle());
        assertEquals("I practiced using lists", entry.getBody());
}
@Test
public void testThatDiaryCanDeleteAnEntry() {
        Diary diary = new Diary("maggie", "2424");
        diary.unLockDiary("2424");
        diary.createEntry("School", "I learnt java today");

        diary.deleteEntry(1);
        try {
            diary.findEntryById(1);
            fail("Entry 1 should be deleted.");
        } catch (IllegalArgumentException expected){

      }

}



}
