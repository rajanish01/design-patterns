package creational.singleton;

public class SingletonMain {
    public static void main(String[] args) {
        Thread t1 = new Thread(() -> DBConnection.getInstance("connection1"));
        Thread t2 = new Thread(() -> DBConnection.getInstance("connection2"));
//        DBConnection connection1 = DBConnection.getInstance("connection1");
//        DBConnection connection2 = DBConnection.getInstance("connection2");
        t1.start();
        t2.start();
    }
}
