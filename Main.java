import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EmployeeDatabase db = new EmployeeDatabase();
        boolean running = true;

        while (running) {
            System.out.println("\n===== Mini Employee Database =====");
            System.out.println("1. Show all Records");
            System.out.println("2. Search and update Records");
            System.out.println("3. Remove Employee");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            String choice = sc.nextLine().trim();

            switch (choice) {
                case "1":
                    db.showAllRecords();
                    break;
                case "2":
                    db.searchAndUpdate(sc);
                    break;
                case "3":
                    db.removeEmployee(sc);
                    break;
                case "4":
                    running = false;
                    System.out.println("Exiting application. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option, please choose 1-4.");
            }
        }

        sc.close();
    }
}
