import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ExpenseTest {

    @Test
    void testAddExpense() {
        ExpenseManager manager = new ExpenseManager();
        manager.addExpense(new Expense("Food", 100));
        assertEquals(1, manager.getExpenses().size());
    }

    @Test
    void testTotalExpense() {
        ExpenseManager manager = new ExpenseManager();
        manager.addExpense(new Expense("Food", 100));
        manager.addExpense(new Expense("Travel", 200));
        assertEquals(300, manager.getTotalExpense());
    }

    @Test
    void testCategoryExpense() {
        ExpenseManager manager = new ExpenseManager();
        manager.addExpense(new Expense("Food", 100));
        manager.addExpense(new Expense("Food", 50));
        assertEquals(150, manager.getCategoryExpense("Food"));
    }
}