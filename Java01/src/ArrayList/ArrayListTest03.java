package ArrayList;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ArrayListTest03 {
    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<String>(); 

        for (int i = 0; i < 4; i++) {
            Scanner keyboard = new Scanner(System.in);
            System.out.println("Digite seu nome: ");
            String nome = keyboard.nextLine();
            names.add(i, nome);
        }

        for (String name : names) {
            System.out.println(name);
        }

    }
}
