package creational.factory;

public class HogRider extends Troop{
    public HogRider() {
        super("Hog Rider", 100, 30.0);
        System.out.println("Hog Rider created with 200 health and 30.0 damage. Attacks by riding a hog!");
    }
}
