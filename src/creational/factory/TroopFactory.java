package creational.factory;

public class TroopFactory {
    public static Troop createTroop(String troopType) {
        switch (troopType.toLowerCase()) {
            case "archer":
                return new Archer();
            case "barbarian":
                return new Barbarian();
            case "hogrider":
                return new HogRider();
            default:
                throw new IllegalArgumentException("Unknown troop type: " + troopType);
        }
    }
}
