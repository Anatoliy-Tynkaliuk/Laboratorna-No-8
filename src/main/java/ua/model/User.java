package ua.model;

import ua.util.Utils;
import java.time.LocalDate;
import java.util.Comparator;

public record User(String username, String email, LocalDate registrationDate)
        implements Comparable<User> {

    public User {
        Utils.validateString(username, "Username");
        Utils.validateEmail(email);
    }

    public static User create(String username, String email) {
        return new User(username, email, LocalDate.now());
    }

    @Override
    public int compareTo(User o) {
        return this.username.compareToIgnoreCase(o.username());
    }



    public static Comparator<User> byUsername() {
        return Comparator.comparing(User::username, String.CASE_INSENSITIVE_ORDER);
    }

    public static Comparator<User> byEmail() {
        return Comparator.comparing(User::email, String.CASE_INSENSITIVE_ORDER);
    }

    public static Comparator<User> byRegistrationDate() {
        return Comparator.comparing(User::registrationDate);
    }

    public static Comparator<User> byUsernameThenEmail() {
        return Comparator.comparing(User::username, String.CASE_INSENSITIVE_ORDER)
                .thenComparing(User::email, String.CASE_INSENSITIVE_ORDER);
    }
}
