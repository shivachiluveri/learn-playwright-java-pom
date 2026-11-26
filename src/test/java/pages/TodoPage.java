package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

/**
 * Page Object for the TodoMVC demo app (https://demo.playwright.dev/todomvc/).
 * Locators live here; tests only call the actions below.
 */
public class TodoPage {

    private static final String URL = "https://demo.playwright.dev/todomvc/";

    private final Page page;
    private final Locator newTodoInput;
    private final Locator todoItems;
    private final Locator todoCount;

    public TodoPage(Page page) {
        this.page = page;
        this.newTodoInput = page.getByPlaceholder("What needs to be done?");
        this.todoItems = page.getByTestId("todo-item");
        this.todoCount = page.getByTestId("todo-count");
    }

    public void open() {
        page.navigate(URL);
    }

    public void addTodo(String text) {
        newTodoInput.fill(text);
        newTodoInput.press("Enter");
    }

    public void toggleTodo(String text) {
        todoItems.filter(new Locator.FilterOptions().setHasText(text))
                 .getByRole(AriaRole.CHECKBOX)
                 .check();
    }

    public void deleteTodo(String text) {
        Locator item = todoItems.filter(new Locator.FilterOptions().setHasText(text));
        item.hover();
        item.getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("Delete")).click();
    }

    public void filterBy(String filter) {
        page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName(filter)).click();
    }

    // Expose locators to tests for assertions
    public Locator todoItems() {
        return todoItems;
    }

    public Locator todoCount() {
        return todoCount;
    }
}
