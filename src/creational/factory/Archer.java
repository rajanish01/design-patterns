package creational.factory;

public class Archer extends Troop {

    public Archer() {
        super("Archer", 80, 15.0);
        System.out.println("Archer created with 80 health and 15.0 damage. Attacks from a distance using a bow!");
    }

}
