package ArrayList;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ArrayListTest02 {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>();

        for (int i = 0; i < 4; i++) {
            String name;
            Scanner  keyboard = new Scanner(System.in);
            System.out.print("U r name: ");
            name = keyboard.nextLine();

            if (name.isEmpty())
                throw  new RuntimeException("U r name cannot be empty! Try once again.");
             else
                names.add(i, name);
        }

        for (String nome : names) {
            System.out.println(nome);
        }

        int index = names.indexOf("lucia");
        System.out.println(index);

        System.out.println(names.isEmpty());

        System.out.println(names.contains("jason"));

    }
 }
