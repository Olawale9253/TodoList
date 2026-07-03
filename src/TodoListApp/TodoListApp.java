package TodoListApp;

import java.util.Scanner;

public class TodoListApp {

    public static String getUserInput(String title, String description) {
        Scanner userInput = new Scanner(System.in);

        int uniqueIdNumber = 1;
        for(int count = 1; count <= uniqueIdNumber; count++) {
            System.out.println("ID:" + uniqueIdNumber);

            System.out.print("Enter title: ");
            title = userInput.nextLine();

            System.out.println("Enter description: ");
            description = userInput.nextLine();
            uniqueIdNumber++;


        }

    return getUserInput(title, description);
    }

    public static String ViewTask(String title, String description, int uniqueIdNumber, boolean completedTask) {


        return  title + " " + description + " " + uniqueIdNumber + " " + completedTask;
    }

    public static int CompleteTask(int uniqueIdNumber) {
        return uniqueIdNumber;
    }

    public static int DeleteTask(int uniqueIdNumber) {
        return uniqueIdNumber;
    }
}
