import java.util.Scanner;

public class EditorApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        UndoRedoManager manager = new UndoRedoManager();
        int choice = 0;

        while (choice != 7) {
            System.out.println("\\n===== UNDO / REDO TEXT EDITOR =====");
            System.out.println("1. Insert Text");
            System.out.println("2. Delete Last Character");
            System.out.println("3. Replace Text");
            System.out.println("4. Undo");
            System.out.println("5. Redo");
            System.out.println("6. View Document");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1:
                        System.out.print("Enter text: ");
                        manager.insert(sc.nextLine());
                        break;
                    case 2:
                        manager.deleteLast();
                        break;
                    case 3:
                        System.out.print("Enter new text: ");
                        manager.replace(sc.nextLine());
                        break;
                    case 4:
                        manager.undo();
                        break;
                    case 5:
                        manager.redo();
                        break;
                    case 6:
                        manager.display();
                        break;
                    case 7:
                        System.out.println("Thank you!");
                        break;
                    default:
                        System.out.println("Invalid choice!");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
            }
        }

        sc.close();
    }
}
