package ua.repository;

import org.junit.jupiter.api.Test;
import ua.model.*;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CommentRepositoryTest {

    @Test
    void testSortByDate() {
        CommentRepository repo = new CommentRepository();
        User u = User.create("alex", "a@mail.com");

        Comment c1 = new Comment(u, "1", LocalDateTime.of(2023,1,1,10,0));
        Comment c2 = new Comment(u, "2", LocalDateTime.of(2023,1,1,12,0));

        repo.add(c1);
        repo.add(c2);

        List<Comment> sorted = repo.sortByDate();

        assertEquals("1", sorted.get(0).content());
    }

    @Test
    void testSortByLength() {
        CommentRepository repo = new CommentRepository();
        User u = User.create("alex", "a@mail.com");

        repo.add(Comment.create(u, "hi"));
        repo.add(Comment.create(u, "hello world"));

        List<Comment> sorted = repo.sortByLength();

        assertEquals("hi", sorted.get(0).content());
    }

    @Test
    void testSortByUser() {
        CommentRepository repo = new CommentRepository();

        User u1 = User.create("alex", "a@mail.com");
        User u2 = User.create("ivan", "i@mail.com");

        repo.add(Comment.create(u2, "2"));
        repo.add(Comment.create(u1, "1"));

        List<Comment> sorted = repo.sortByUser();

        assertEquals("alex", sorted.get(0).user().username());
    }

    @Test
    void testFindByUser() {
        CommentRepository repo = new CommentRepository();

        User u1 = User.create("alex", "a@mail.com");
        User u2 = User.create("ivan", "i@mail.com");

        repo.add(new Comment(u1, "Nice", LocalDateTime.now()));
        repo.add(new Comment(u2, "Cool", LocalDateTime.now()));
        repo.add(new Comment(u1, "Awesome", LocalDateTime.now()));

        var comments = repo.findByUser("alex");

        assertEquals(2, comments.size());
    }

    @Test
    void testFindByWord() {
        CommentRepository repo = new CommentRepository();

        User u = User.create("alex", "a@mail.com");

        repo.add(new Comment(u, "This is great!", LocalDateTime.now()));
        repo.add(new Comment(u, "Nothing here", LocalDateTime.now()));

        var result = repo.findByWord("great");

        assertEquals(1, result.size());
        assertTrue(result.get(0).content().contains("great"));
    }
}
