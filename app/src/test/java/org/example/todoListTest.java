package org.example;

import org.junit.jupiter.api.*; //instead of doing individual like BeforeEach, Test, etc. 
import static org.junit.jupiter.api.Assertions.*;

class todoListTest {
  private todoList list;

    @BeforeEach
    void setUp() {
        todoList list = new todoList();
    }

    // --- add() ---

    @Test
    void addValidTask() {
        list.add("Buy milk");
        assertEquals(1, list.size());
        assertTrue(list.containsTask("Buy milk"));
    }

    @Test
    void addNullTaskIsIgnored() {
        list.add(null);
        assertEquals(0, list.size());
    }

    @Test
    void addBlankTaskIsIgnored() {
        list.add("   ");
        assertEquals(0, list.size());
    }

    @Test
    void addEmptyStringIsIgnored() {
        list.add("");
        assertEquals(0, list.size());
    }

    @Test
    void addTrimsWhitespace() {
        list.add("  Clean house  ");
        assertTrue(list.containsTask("Clean house"));
    }

    @Test
    void addMultipleTasks() {
        list.add("Task A");
        list.add("Task B");
        assertEquals(2, list.size());
    }

    // --- complete() ---

    @Test
    void completeExistingTask() {
        list.add("Buy eggs");
        list.complete("Buy eggs");
        assertTrue(list.isCompleted("Buy eggs"));
    }

    @Test
    void completeCaseInsensitive() {
        list.add("Buy eggs");
        list.complete("BUY EGGS");
        assertTrue(list.isCompleted("Buy eggs"));
    }

    @Test
    void completeNonExistentTaskDoesNotThrow() {
        assertDoesNotThrow(() -> list.complete("Ghost task"));
    }

    @Test
    void completeNullDoesNotThrow() {
        assertDoesNotThrow(() -> list.complete(null));
    }

    @Test
    void completeAlreadyCompletedTaskDoesNotThrow() {
        list.add("Task");
        list.complete("Task");
        assertDoesNotThrow(() -> list.complete("Task"));
        assertTrue(list.isCompleted("Task"));
    }

    // --- complete() (view) & incomplete() ---

    @Test
    void completeViewReturnsOnlyCompletedTasks() {
        list.add("A");
        list.add("B");
        list.complete("A");
        var completed = list.complete();
        assertEquals(1, completed.size());
    }

    @Test
    void incompleteViewReturnsOnlyIncompleteTasks() {
        list.add("A");
        list.add("B");
        list.complete("A");
        var incomplete = list.incomplete();
        assertEquals(1, incomplete.size());
    }

    @Test
    void completeViewEmptyListReturnsEmpty() {
        var completed = list.complete();
        assertTrue(completed.isEmpty());
    }

    @Test
    void incompleteViewEmptyListReturnsEmpty() {
        var incomplete = list.incomplete();
        assertTrue(incomplete.isEmpty());
    }

    // --- all() ---

    @Test
    void allDoesNotThrowOnEmptyList() {
        assertDoesNotThrow(() -> list.all());
    }

    @Test
    void allShowsAllTasks() {
        list.add("X");
        list.add("Y");
        list.complete("X");
        // Just verify sizes via helpers; display output goes to stdout
        assertEquals(2, list.size());
    }

    // --- clear() ---

    @Test
    void clearEmptiesTheList() {
        list.add("A");
        list.add("B");
        list.clear();
        assertEquals(0, list.size());
    }

    @Test
    void clearOnEmptyListDoesNotThrow() {
        assertDoesNotThrow(() -> list.clear());
    }

    @Test
    void clearRemovesCompletedAndIncomplete() {
        list.add("A");
        list.add("B");
        list.complete("A");
        list.clear();
        assertEquals(0, list.size());
        assertTrue(list.complete().isEmpty());
        assertTrue(list.incomplete().isEmpty());
    }
}





    

