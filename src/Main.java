import java.util.ArrayList;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    static void displayMenu() {
        Scanner scanner = new Scanner(System.in);
        Todolijst Todolijst1 = new Todolijst();

        System.out.println("--------------------------------------");
        System.out.println("ToDo list to keep track of your todo's");
        System.out.println("--------------------------------------");
        System.out.println("""
                    a: to add an item to the list
                    r: to remove an item from the list
                    s: to show the list of item in the todo list
                    """);
        System.out.print("Enter a letter to add, remove or show all todo's: ");


        char choice = scanner.next().charAt(0);

        switch (choice) {
            case 'a': Todolijst1.enterTodolist();
                break;
            case 'r': Todolijst1.removeItemfromTodoList();
                break;
            case 's': Todolijst1.showTodoList();
                break;
            case 'x': System.exit(0);
                break;
        }

    //    scanner.close();

    }
    public static void main(String[] args) {

        displayMenu();


    }
}