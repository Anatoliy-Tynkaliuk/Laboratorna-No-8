
import org.junit.jupiter.api.Test;
import ua.exceptions.InvalidDataException;
import ua.model.*;
        import ua.repository.UserRepository;

import java.time.LocalDate;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

public class ValidationTests {

    @Test
    void testValidUserCreated() {
        User u = new User("petro", "petro@mail.com", LocalDate.now());
        assertEquals("petro", u.username());
        assertEquals("petro@mail.com", u.email());
    }

    @Test
    void testValidPostCreated() {
        User u = new User("ivan", "ivan@mail.com", LocalDate.now());
        Post p = new Post(u, "Hello", PostType.TEXT, LocalDateTime.now());
        assertEquals("Hello", p.content());
        assertEquals(PostType.TEXT, p.type());
    }

    @Test
    void testValidMessageCreated() {
        User a = new User("a", "a@mail.com", LocalDate.now());
        User b = new User("b", "b@mail.com", LocalDate.now());
        Message m = new Message(a, b, "Hi!", LocalDateTime.now());
        assertEquals("Hi!", m.content());
        assertEquals("a", m.sender().username());
        assertEquals("b", m.receiver().username());
    }

    @Test
    void testValidCommentCreated() {
        User u = new User("alex", "alex@mail.com", LocalDate.now());
        Comment c = new Comment(u, "Nice work!", LocalDateTime.now());
        assertEquals("Nice work!", c.content());
    }

    @Test
    void testValidFriendRequestCreated() {
        User s = new User("sender", "s@mail.com", LocalDate.now());
        User r = new User("receiver", "r@mail.com", LocalDate.now());
        FriendRequest fr = new FriendRequest(s, r, FriendRequest.Status.PENDING, LocalDateTime.now());
        assertEquals(FriendRequest.Status.PENDING, fr.status());
    }


    @Test
    void testInvalidUser() {
        RuntimeException ex = assertThrows(RuntimeException.class,
                () -> new User("", "wrong", null));

        String msg = ex.getCause().getMessage();

        assertTrue(msg.contains("username: cannot be empty"));
        assertTrue(msg.contains("email: invalid format"));
        assertTrue(msg.contains("registrationDate: cannot be null"));
    }

    @Test
    void testInvalidPost() {
        RuntimeException ex = assertThrows(RuntimeException.class,
                () -> new Post(null, "", null, null));

        String msg = ex.getCause().getMessage();

        assertTrue(msg.contains("user: cannot be null"));
        assertTrue(msg.contains("content: cannot be empty"));
        assertTrue(msg.contains("type: cannot be null"));
        assertTrue(msg.contains("postDate: cannot be null"));
    }

    @Test
    void testInvalidMessage() {
        RuntimeException ex = assertThrows(RuntimeException.class,
                () -> new Message(null, null, "", null));

        String msg = ex.getCause().getMessage();

        assertTrue(msg.contains("sender: cannot be null"));
        assertTrue(msg.contains("receiver: cannot be null"));
        assertTrue(msg.contains("content: cannot be empty"));
        assertTrue(msg.contains("sentDate: cannot be null"));
    }

    @Test
    void testInvalidComment() {
        RuntimeException ex = assertThrows(RuntimeException.class,
                () -> new Comment(null, " ", null));

        String msg = ex.getCause().getMessage();

        assertTrue(msg.contains("user: cannot be null"));
        assertTrue(msg.contains("content: cannot be empty"));
        assertTrue(msg.contains("commentDate: cannot be null"));
    }

    @Test
    void testInvalidFriendRequest() {
        RuntimeException ex = assertThrows(RuntimeException.class,
                () -> new FriendRequest(null, null, null, null));

        String msg = ex.getCause().getMessage();

        assertTrue(msg.contains("sender: cannot be null"));
        assertTrue(msg.contains("receiver: cannot be null"));
        assertTrue(msg.contains("status: cannot be null"));
        assertTrue(msg.contains("requestDate: cannot be null"));
    }


    @Test
    void testRepositoryAcceptsValidObject() {
        UserRepository repo = new UserRepository();

        User u = new User("kate", "kate@mail.com", LocalDate.now());
        repo.add(u);

        assertEquals(1, repo.getAll().size());
        assertEquals("kate", repo.getAll().get(0).username());
    }

    @Test
    void testRepositoryRejectsInvalidObject() {
        UserRepository repo = new UserRepository();

        RuntimeException ex = assertThrows(RuntimeException.class,
                () -> repo.add(new User("", "bad", null)));

        assertNotNull(ex.getCause());
        assertTrue(ex.getCause().getMessage().contains("username: cannot be empty"));
    }

    @Test
    void testRepositoryDoesNotAddDuplicates() {
        UserRepository repo = new UserRepository();

        User u1 = new User("mike", "mike@mail.com", LocalDate.now());
        User u2 = new User("mike", "mike@mail.com", LocalDate.now());

        repo.add(u1);
        repo.add(u2);

        assertEquals(1, repo.getAll().size());
    }

    @Test
    void testRepositorySortByIdentityAsc() {
        UserRepository repo = new UserRepository();

        repo.add(new User("stas", "s@s.com", LocalDate.now()));
        repo.add(new User("alex", "a@a.com", LocalDate.now()));

        var sorted = repo.sortByIdentity("asc");

        assertEquals("alex", sorted.get(0).username());
        assertEquals("stas", sorted.get(1).username());
    }

    @Test
    void testRepositorySortByIdentityDesc() {
        UserRepository repo = new UserRepository();

        repo.add(new User("stas", "s@s.com", LocalDate.now()));
        repo.add(new User("alex", "a@a.com", LocalDate.now()));

        var sorted = repo.sortByIdentity("desc");

        assertEquals("stas", sorted.get(0).username());
        assertEquals("alex", sorted.get(1).username());
    }
}
