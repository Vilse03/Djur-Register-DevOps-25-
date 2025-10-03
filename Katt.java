// Subklass för katter hos adoptionshemmet, visar namn, ålder och kastreringsstatus.
public class Katt extends Animal {
    private boolean isKastrerad;

    public Katt(String name, int age, boolean isKastrerad) {
        super(name, age);
        this.isKastrerad = isKastrerad;
    }

    @Override
    public String getData() {
        String status = isKastrerad ? "Ja" : "Nej";
        return "Katt: " + super.getData() + " - Kastrerad: " + status;
    }
}

