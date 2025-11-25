package ua.repository;

import org.junit.jupiter.api.Test;
import ua.model.*;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PostRepositoryTest {

    @Test
    void testSortByDate() {
        PostRepository repo = new PostRepository();
        User u = User.create("alex", "a@mail.com");

        Post p1 = new Post(u, "text1", PostType.TEXT,
                LocalDateTime.of(2024, 1, 1, 10, 0));
        Post p2 = new Post(u, "text2", PostType.TEXT,
                LocalDateTime.of(2024, 1, 1, 12, 0));

        repo.add(p1);
        repo.add(p2);

        List<Post> sorted = repo.sortByDate();

        assertEquals("text1", sorted.get(0).content());
    }

    @Test
    void testSortByContentLength() {
        PostRepository repo = new PostRepository();
        User u = User.create("alex", "a@mail.com");

        repo.add(new Post(u, "hi", PostType.TEXT, LocalDateTime.now()));
        repo.add(new Post(u, "hello world", PostType.TEXT, LocalDateTime.now()));

        List<Post> sorted = repo.sortByContentLength();

        assertEquals("hi", sorted.get(0).content());
    }

    @Test
    void testSortByType() {
        PostRepository repo = new PostRepository();
        User u = User.create("alex", "a@mail.com");

        repo.add(new Post(u, "aaa", PostType.VIDEO, LocalDateTime.now()));
        repo.add(new Post(u, "bbb", PostType.IMAGE, LocalDateTime.now()));
        repo.add(new Post(u, "ccc", PostType.TEXT, LocalDateTime.now()));

        List<Post> sorted = repo.sortByType();

        assertEquals(PostType.IMAGE, sorted.get(0).type());
        assertEquals(PostType.TEXT, sorted.get(1).type());
        assertEquals(PostType.VIDEO, sorted.get(2).type());
    }

    @Test
    void testFindByType() {
        PostRepository repo = new PostRepository();

        User u = User.create("alex", "a@mail.com");

        repo.add(new Post(u, "Hello", PostType.TEXT, LocalDateTime.now()));
        repo.add(new Post(u, "Photo", PostType.IMAGE, LocalDateTime.now()));

        var textPosts = repo.findByType(PostType.TEXT);

        assertEquals(1, textPosts.size());
        assertEquals(PostType.TEXT, textPosts.get(0).type());
    }

    @Test
    void testFindByKeyword() {
        PostRepository repo = new PostRepository();
        User u = User.create("alex", "a@mail.com");

        repo.add(new Post(u, "Java streams tutorial", PostType.TEXT, LocalDateTime.now()));
        repo.add(new Post(u, "Random post", PostType.TEXT, LocalDateTime.now()));

        var result = repo.findByKeyword("java");

        assertEquals(1, result.size());
        assertEquals("Java streams tutorial", result.get(0).content());
    }
}
