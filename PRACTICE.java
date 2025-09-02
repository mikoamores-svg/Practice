import java.util.ArrayList;
import java.util.Scanner;

public class PRACTICE {
    public static void main(String[] args) {
        ArrayList<String> tasks = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        //this while loop keeps the app running till the user exits
        while (true) {
            System.out.println("\n to do list: ");
            for (int i = 0; i < tasks.size() ; i++) {
                System.out.println((i + 1) + ". " + tasks.get(i));
            }
            System.out.println("\nMenu: ");
            System.out.println("1. Add Task");
            System.out.println("2. Remove Task");
            System.out.println("3. Exit");
            System.out.println("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            if(choice == 1) {
                System.out.println("Enter new task : ");
                String task = scanner.nextLine();
                tasks.add(task);
                System.out.println("Task Added!");
            } else if (choice == 2) {
                System.out.println("Enter task number to remove: ");
                int removeIndex = scanner.nextInt() - 1;
                scanner.nextLine();
                if (removeIndex >= 0 && removeIndex < tasks.size()) {
                    tasks.remove(removeIndex);
                    System.out.println("Task removed");
                } else {
                    System.out.println("Invalid task number");
                }
            }else if (choice == 3){
                System.out.println("Goodbye");
                break;
            } else{
                System.out.println("invalid Option, Try Again");
            }
        }
        scanner.close();
    }
}