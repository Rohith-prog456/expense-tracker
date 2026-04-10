import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ExpenseManager manager = new ExpenseManager();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1.Add Expense 2.View 3.Total 4.Category Total 5.Exit");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter category: ");
                    String cat = sc.nextLine();
                    System.out.print("Enter amount: ");
                    double amt = sc.nextDouble();
                    manager.addExpense(new Expense(cat, amt));
                    break;

                case 2:
                    for (Expense e : manager.getExpenses()) {
                        System.out.println(e);
                    }
                    break;

                case 3:
                    System.out.println("Total: ₹" + manager.getTotalExpense());
                    break;

                case 4:
                    System.out.print("Enter category: ");
                    String c = sc.nextLine();
                    System.out.println("Total: ₹" + manager.getCategoryExpense(c));
                    break;

                case 5:
                    System.exit(0);
            }
        }
    }
}