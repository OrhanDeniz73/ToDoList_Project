import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;


public class Todolijst {

    static HashMap<Integer, String> TodoList = new HashMap<>();

    Scanner scanner = new Scanner(System.in);

    static int i = 0;
    String note = " ";
    public void enterTodolist()
    {
        while (!note.equals(("q"))) {
            System.out.print("Enter a note: ");
            note = scanner.nextLine();
            if (note.equals("q"))
            {
                break;
            }
            i++;
            TodoList.put(i,note);
        }
        Main.displayMenu();
       // scanner.close();

    }

  public void removeItemfromTodoList()
   {
   //    System.out.print("\033[H\033[2J");
       int number;
       System.out.print("Enter a number for an item to be removed: ");
       number = scanner.nextInt();
       TodoList.remove(number);
    //   scanner.close();
       Main.displayMenu();
   }

   public void showTodoList()
   {
       for (Map.Entry<Integer, String> mapElement : TodoList.entrySet()) {
           Integer key = mapElement.getKey();
           String value = mapElement.getValue();
           System.out.println(key + ": " + value);
        }
       System.out.println();
       System.out.println();
       System.out.print("Press m to go back to menu: ");
       String menu = scanner.nextLine();
       if (menu.equals("m")) {
           Main.displayMenu();
       }
    }
}
