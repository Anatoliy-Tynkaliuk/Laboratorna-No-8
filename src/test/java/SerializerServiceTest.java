package ua.io;

import org.junit.jupiter.api.Test;
import ua.exceptions.DataSerializationException;
import ua.model.*;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class SerializerServiceTest {


    @Test
    void testJsonSerializationAndDeserializationUser() {
        List<User> users = List.of(
                User.create("alex", "alex@mail.com"),
                User.create("kate", "kate@mail.com")
        );

        SerializerService.saveToJson("test_users.json", users);
        List<User> restored = SerializerService.loadFromJson("test_users.json", User.class);

        assertEquals(users.size(), restored.size());
        assertEquals(users.get(0).username(), restored.get(0).username());
        assertEquals(users.get(0).email(), restored.get(0).email());
    }

    @Test
    void testJsonRestoredDataEqualityUser() {
        User u1 = User.create("alex", "alex@mail.com");
        User u2 = User.create("bob", "bob@mail.com");

        List<User> original = List.of(u1, u2);

        SerializerService.saveToJson("test_users_full.json", original);
        List<User> restored = SerializerService.loadFromJson("test_users_full.json", User.class);

        assertEquals(original.size(), restored.size());
        for (int i = 0; i < original.size(); i++) {
            assertEquals(original.get(i).username(), restored.get(i).username());
            assertEquals(original.get(i).email(), restored.get(i).email());
        }
    }


    @Test
    void testYamlSerializationAndDeserializationUser() {
        List<User> users = List.of(
                User.create("mark", "mark@mail.com")
        );

        SerializerService.saveToYaml("test_users.yaml", users);
        List<User> restored = SerializerService.loadFromYaml("test_users.yaml", User.class);

        assertEquals(users.size(), restored.size());
        assertEquals(users.get(0).username(), restored.get(0).username());
    }


    @Test
    void testJsonCorruptedFileThrowsException() throws IOException {
        FileWriter fw = new FileWriter("corrupted.json");
        fw.write("{ invalid json ...");
        fw.close();

        assertThrows(DataSerializationException.class,
                () -> SerializerService.loadFromJson("corrupted.json", User.class));
    }


    @Test
    void testYamlCorruptedFileThrowsException() throws IOException {
        FileWriter fw = new FileWriter("corrupted.yaml");
        fw.write("::: invalid yaml :::");
        fw.close();

        assertThrows(DataSerializationException.class,
                () -> SerializerService.loadFromYaml("corrupted.yaml", User.class));
    }


    @Test
    void testPostSerialization() {
        User u = User.create("alex", "alex@mail.com");
        Post p = new Post(u, "Hello world", PostType.TEXT, LocalDateTime.now());

        SerializerService.saveToJson("post.json", List.of(p));
        List<Post> restored = SerializerService.loadFromJson("post.json", Post.class);

        assertEquals(p.content(), restored.get(0).content());
        assertEquals(p.type(), restored.get(0).type());
    }


    @Test
    void testCommentSerialization() {
        User u = User.create("alex", "alex@mail.com");
        Comment c = new Comment(u, "Nice work!", LocalDateTime.now());

        SerializerService.saveToJson("comment.json", List.of(c));
        List<Comment> restored = SerializerService.loadFromJson("comment.json", Comment.class);

        assertEquals(c.content(), restored.get(0).content());
    }


    @Test
    void testMessageSerialization() {
        User u = User.create("alex", "alex@mail.com");
        Message m = new Message(u, u, "Hi!", LocalDateTime.now());

        SerializerService.saveToJson("message.json", List.of(m));
        List<Message> restored = SerializerService.loadFromJson("message.json", Message.class);

        assertEquals(m.content(), restored.get(0).content());
        assertEquals(m.sender().username(), restored.get(0).sender().username());
    }


    @Test
    void testFriendRequestSerialization() {
        User u = User.create("alex", "alex@mail.com");
        FriendRequest r = new FriendRequest(u, u, FriendRequest.Status.PENDING, LocalDateTime.now());

        SerializerService.saveToJson("request.json", List.of(r));
        List<FriendRequest> restored = SerializerService.loadFromJson("request.json", FriendRequest.class);

        assertEquals(r.status(), restored.get(0).status());
        assertEquals(r.sender().username(), restored.get(0).sender().username());
    }
}
