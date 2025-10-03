// Adoptions system för husdjur, hjälper till att hitta tillgängliga husdjur för adoption
// och hanterar information om djuren.

// Superklass för alla husdjur
public class Animal {
    private String name;
    private int age;

    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public String getData() {
        return name + ", " + age + " år";
    }
}

