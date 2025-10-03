// Register som har alla djur i en lista och kan söka i den.

import java.util.ArrayList;

public class Register {
    private ArrayList<Animal> djurLista;

    public Register() {
        djurLista = new ArrayList<>();
        djurLista.add(new Hund("Frasse", 10, "Jack Russell"));
        djurLista.add(new Katt("Sigge", 8, true));
        djurLista.add(new Katt("Charlie", 5, false));
        djurLista.add(new Hund("Oliver", 2, "Labrador"));
    }

    public ArrayList<Animal> taDjurLista(String sokNamn) {
        ArrayList<Animal> resultat = new ArrayList<>();
        String needle = sokNamn.toLowerCase();
        for (Animal djur : djurLista) {
            if (djur.getName().toLowerCase().contains(needle)) {
                resultat.add(djur);
            }
        }
        return resultat;
    }
}

