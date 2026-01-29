package creational.factory;

public class Barbarian extends Troop {

    public Barbarian() {
        super("Barbarian", 150, 25.0);
        System.out.println("Barbarian created with 150 health and 25.0 damage. Attacks using a sword!");
    }

}
