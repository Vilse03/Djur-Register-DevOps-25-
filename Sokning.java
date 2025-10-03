// Sökningsprogrammet, man kan söka efter djur via deras namn. 

import java.util.ArrayList;
import java.util.Scanner;

public class Sokning {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Register register = new Register();

        System.out.println("Välkommen till adoptionshemmet för husdjur!");
        System.out.print("Sök efter djurets namn för information: ");
        String input = scanner.nextLine();

        ArrayList<Animal> resultat = register.taDjurLista(input);

        System.out.println("Sökresultat:");
        if (resultat.isEmpty()) {
            System.out.println("Inga djur hittades med detta namn - " + input);
        } else {
            for (Animal djur : resultat) {
                System.out.println(djur.getData());
            }
        }
        scanner.close();
    }
}

