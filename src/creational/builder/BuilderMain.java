package creational.builder;

public class BuilderMain {

    public static void main(String[] args) {

        Email email = new EmailBuilder().builder()
                .setTo("abc@xyz.com")
                .setBody("Hello World!")
                .setCc("def@ghi.com")
                .build();

        System.out.println(email.toString());

    }

}
