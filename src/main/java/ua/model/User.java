package ua.model;

import ua.exceptions.InvalidDataException;
import ua.util.Utils;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.logging.Logger;

public record User(String username, String email, LocalDate registrationDate)
        implements Comparable<User>, Validatable {

    private static final Logger logger = Logger.getLogger(User.class.getName());

    public User {
        StringBuilder sb = new StringBuilder();

        if (username == null || username.isBlank())
            sb.append("username: cannot be empty; ");

        try {
            Utils.validateEmail(email);
        } catch (Exception e) {
            sb.append("email: invalid format; ");
        }

        if (registrationDate == null)
            sb.append("registrationDate: cannot be null; ");

        if (sb.length() > 0) {
            logger.warning("User validation failed: " + sb);
            throw new RuntimeException(new InvalidDataException(sb.toString()));
        }

        logger.info("User created successfully: " + username);
    }

    public static User create(String username, String email) {
        return new User(username, email, LocalDate.now());
    }

    @Override
    public int compareTo(User o) {
        return this.username.compareToIgnoreCase(o.username());
    }

    // --- COMPARATORS (НЕ ЗМІНЕНО) ---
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

    @Override
    public void validate() throws InvalidDataException {
        StringBuilder sb = new StringBuilder();

        if (username == null || username.isBlank())
            sb.append("username: cannot be empty; ");

        try {
            Utils.validateEmail(email);
        } catch (Exception e) {
            sb.append("email: invalid format; ");
        }

        if (registrationDate == null)
            sb.append("registrationDate: cannot be null; ");

        if (sb.length() > 0)
            throw new InvalidDataException(sb.toString());
    }
}
