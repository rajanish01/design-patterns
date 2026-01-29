package creational.factory;

public class Troop {

    private final String type;
    private final int health;
    private final double damage;

    public Troop(String type, int health, double damage) {
        this.type = type;
        this.health = health;
        this.damage = damage;
    }

    public String getType() {
        return type;
    }

    public int getHealth() {
        return health;
    }

    public double getDamage() {
        return damage;
    }

}
