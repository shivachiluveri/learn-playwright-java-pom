package tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pages.TodoPage;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class TodoTest extends BaseTest {

    private TodoPage todo;

    @BeforeEach
    void openApp() {
        todo = new TodoPage(page);
        todo.open();
    }

    @Test
    void canAddTwoTodoItems() {
        todo.addTodo("Buy milk");
        todo.addTodo("Write tests");

        assertThat(todo.todoItems()).hasCount(2);
        assertThat(todo.todoItems().nth(0)).hasText("Buy milk");
        assertThat(todo.todoItems().nth(1)).hasText("Write tests");
    }

    @Test
    void canCompleteTodoAndSeeItUnderCompleted() {
        todo.addTodo("Buy milk");
        todo.addTodo("Write tests");
        todo.toggleTodo("Buy milk");

        todo.filterBy("Completed");
        assertThat(todo.todoItems()).hasCount(1);
        assertThat(todo.todoItems()).hasText("Buy milk");
    }

    @Test
    void canDeleteTodo() {
        todo.addTodo("Buy milk");
        todo.addTodo("Write tests");
        todo.deleteTodo("Buy milk");

        assertThat(todo.todoItems()).hasCount(1);
        assertThat(todo.todoItems()).hasText("Write tests");
    }
}
