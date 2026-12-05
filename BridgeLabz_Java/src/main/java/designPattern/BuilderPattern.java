package designPattern;

/*
 * 4. Builder Pattern
 *
 * Build a complex object step by step, setting only the fields you need.
 *  1. Create User class with private fields.
 *  2. Make constructor private.
 *  3. Create static inner Builder class.
 *  4. Add setter-like methods returning Builder.
 *  5. Add build() method.
 *  6. Create User object using Builder.
 */
public class BuilderPattern {

    // Immutable user that can only be created through its Builder
    static class User {
        // Required fields
        private final String firstName;
        private final String lastName;
        // Optional fields
        private final int age;
        private final String phoneNumber;
        private final String address;

        // Private constructor: only the Builder calls it
        private User(Builder userBuilder) {
            this.firstName = userBuilder.firstName;
            this.lastName = userBuilder.lastName;
            this.age = userBuilder.age;
            this.phoneNumber = userBuilder.phoneNumber;
            this.address = userBuilder.address;
        }

        @Override
        public String toString() {
            return "User{name='" + firstName + " " + lastName + "', age=" + age
                    + ", phone='" + phoneNumber + "', address='" + address + "'}";
        }

        // Static inner Builder that collects values step by step
        static class Builder {
            private final String firstName;
            private final String lastName;
            private int age;
            private String phoneNumber = "Not provided";
            private String address = "Not provided";

            // Required fields go in the Builder's constructor
            Builder(String firstName, String lastName) {
                this.firstName = firstName;
                this.lastName = lastName;
            }

            // Each method returns the Builder so calls can be chained
            Builder age(int age) {
                this.age = age;
                return this;
            }

            Builder phoneNumber(String phoneNumber) {
                this.phoneNumber = phoneNumber;
                return this;
            }

            Builder address(String address) {
                this.address = address;
                return this;
            }

            // Validates the data and creates the final User
            User build() {
                if (age < 0) {
                    throw new IllegalStateException("Age cannot be negative");
                }
                return new User(this);
            }
        }
    }

    public static void main(String[] args) {
        // Every optional field filled in
        User fullUser = new User.Builder("Rithika", "S")
                .age(21)
                .phoneNumber("9876543210")
                .address("Chennai")
                .build();

        // Only the required fields
        User minimalUser = new User.Builder("Arun", "K").build();

        System.out.println(fullUser);
        System.out.println(minimalUser);

        // Invalid data is rejected by build()
        try {
            new User.Builder("Test", "User").age(-5).build();
        } catch (IllegalStateException invalidUser) {
            System.out.println("Error: " + invalidUser.getMessage());
        }
    }
}