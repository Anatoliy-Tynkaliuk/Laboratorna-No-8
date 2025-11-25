package ua.repository;

import ua.model.User;
import java.util.Comparator;
import java.util.List;
import java.util.logging.Logger;

public class UserRepository extends GenericRepository<User> {

    private static final Logger logger = Logger.getLogger(UserRepository.class.getName());

    public UserRepository() {
        super(User::username);
    }

    public List<User> sortByUsername() {
        logger.info("Сортування юзерів за username");
        return getAll().stream()
                .sorted(User.byUsername())
                .toList();
    }

    public List<User> sortByEmail() {
        logger.info("Сортування юзерів за email");
        return getAll().stream()
                .sorted(User.byEmail())
                .toList();
    }

    public List<User> sortByRegistrationDate() {
        logger.info("Сортування юзерів за registrationDate");
        return getAll().stream()
                .sorted(User.byRegistrationDate())
                .toList();
    }
    public List<User> findByEmailDomain(String domain) {
        logger.info("Пошук користувачів за доменом: " + domain);

        return getAll().stream()
                .filter(u -> u.email().endsWith(domain))
                .toList();
    }

    public List<User> findByUsernamePrefix(String prefix) {
        logger.info("Пошук користувачів за префіксом: " + prefix);

        return getAll().stream()
                .filter(u -> u.username().startsWith(prefix))
                .toList();
    }

    public long countUsersWithDomain(String domain) {
        return getAll().stream()
                .filter(u -> u.email().endsWith(domain))
                .count();
    }

    public String concatenateUsernames() {
        return getAll().stream()
                .map(User::username)
                .reduce("", (a, b) -> a + " " + b);
    }
}