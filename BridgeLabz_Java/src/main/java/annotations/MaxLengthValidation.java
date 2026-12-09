package annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Field;
import java.util.Scanner;

/*
Field Validation Using a @MaxLength Annotation
Define an annotation @MaxLength(int value) for fields.
Apply it to the username and city fields of a User class.
Validate the values in the constructor using reflection and throw an IllegalArgumentException if a value is too long.
Read the values from the user until they are valid.
*/
@Retention(RetentionPolicy.RUNTIME)
// FIELD target allows the annotation only on variables
@Target(ElementType.FIELD)
@interface MaxLength {
    int value();
}

class User {

    @MaxLength(10)
    private String username;

    @MaxLength(15)
    private String city;

    User(String username, String city) {
        this.username = username;
        this.city = city;
        validate();
    }

    // checks every field that carries @MaxLength
    private void validate() {
        for (Field field : getClass().getDeclaredFields()) {
            MaxLength max = field.getAnnotation(MaxLength.class);
            if (max == null) continue;
            try {
                String value = (String) field.get(this);
                if (value.length() > max.value()) {
                    throw new IllegalArgumentException(field.getName() + " must be at most "
                            + max.value() + " characters (got " + value.length() + ")");
                }
            } catch (IllegalAccessException e) {
                throw new RuntimeException(e);
            }
        }
    }

    @Override
    public String toString() {
        return "User{username='" + username + "', city='" + city + "'}";
    }
}

public class MaxLengthValidation {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // repeat until the User object is created without an exception
        while (true) {
            System.out.print("Enter username: ");
            String username = sc.nextLine().trim();
            System.out.print("Enter city: ");
            String city = sc.nextLine().trim();

            try {
                User user = new User(username, city);
                System.out.println("User created: " + user);
                break;
            } catch (IllegalArgumentException e) {
                System.out.println("Validation failed: " + e.getMessage() + "\n");
            }
        }
        sc.close();
    }
}