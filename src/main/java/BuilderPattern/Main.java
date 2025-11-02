package BuilderPattern;

public class Main {
    public static void main(String[] args) {
        User user = new User.UserBuilder()
                .setFirstName("Mayur")
                .setLastName("Baghla")
                .setAge(32)
                .setCity("Gurgaon")
                .setPhone("9999999999")
                .build();

        System.out.println("User created: " + user);
    }
}