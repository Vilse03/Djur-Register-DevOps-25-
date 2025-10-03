// Subklass till Main
public class Hund extends Animal {
    private String ras;

    public Hund(String name, int age, String ras) {
        super(name, age);
        this.ras = ras;
    }

    @Override
    public String getData() {
        return "Hund: " + super.getData() + " - Ras: " + ras;
    }
}

