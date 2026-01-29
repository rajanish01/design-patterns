package creational.factory;

import java.util.Scanner;

public class FactoryMain {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String troopType = sc.nextLine();
        // Creating conditions for every class where we need to create a troop is not feasible. Instead we use Factory Pattern.
//        switch (troopType) {
//            case "Barbarian" -> {
//                Troop barbarian = new Barbarian();
//            }
//            case "Archer" -> {
//                Troop archer = new Archer();
//            }
//            case "HogRider" -> {
//                Troop hogRider = new HogRider();
//            }
//            default -> System.out.println("Invalid troop type.");
//        }
        // Using Factory Pattern to create troops
        Troop troop = TroopFactory.createTroop(troopType);

        System.out.printf("%s Troop created successfully.", troop.getType());
    }

}
