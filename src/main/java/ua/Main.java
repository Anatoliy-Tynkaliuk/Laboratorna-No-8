package ua;

import ua.exceptions.InvalidDataException;
import ua.model.*;
import ua.repository.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.logging.Logger;

public class Main {

    private static final Logger logger = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) {

        logger.info("Start program:");

        UserRepository userRepo = new UserRepository();
        PostRepository postRepo = new PostRepository();
        CommentRepository commentRepo = new CommentRepository();
        MessageRepository messageRepo = new MessageRepository();
        FriendRequestRepository requestRepo = new FriendRequestRepository();
        try {
            User u1 = new User("andrew", "andrew@mail.com", LocalDate.now());
            userRepo.add(u1);
            System.out.println("Created user OK: " + u1);
        } catch (RuntimeException e) {
            System.out.println("ERROR creating valid user");
        }

        try {
            User u2 = new User("", "wrong_email", LocalDate.now());
            userRepo.add(u2);
        } catch (RuntimeException e) {
            System.out.println("\n=== INVALID USER ERROR ===");
            System.out.println(e.getCause().getMessage());
        }

        try {
            User u3 = new User("mike", "mike@mail.com", LocalDate.now());
            userRepo.add(u3);

            Post p = new Post(u3, "Hello!", PostType.TEXT, LocalDateTime.now());
            postRepo.add(p);

            System.out.println("Created post OK: " + p);
        } catch (RuntimeException e) {
            System.out.println("Unexpected error creating valid post");
        }

        try {
            Post p2 = new Post(null, "", null, null);
            postRepo.add(p2);
        } catch (RuntimeException e) {
            System.out.println("\n=== INVALID POST ERROR ===");
            System.out.println(e.getCause().getMessage());
        }

        try {
            User u4 = new User("kate", "kate@mail.com", LocalDate.now());
            userRepo.add(u4);
            Comment c = new Comment(u4, "Nice work!", LocalDateTime.now());
            commentRepo.add(c);
        } catch (RuntimeException e) {
            System.out.println("Unexpected comment error");
        }

        try {
            Comment c2 = new Comment(null, " ", null);
            commentRepo.add(c2);
        } catch (RuntimeException e) {
            System.out.println("\n=== INVALID COMMENT ERROR ===");
            System.out.println(e.getCause().getMessage());
        }

        try {
            User u5 = new User("alice", "alice@mail.com", LocalDate.now());
            User u6 = new User("stas", "stas@mail.com", LocalDate.now());
            Message m = new Message(u5, u6, "Hi!", LocalDateTime.now());
            messageRepo.add(m);
        } catch (RuntimeException e) {
            System.out.println("Unexpected message error");
        }

        try {
            Message m2 = new Message(null, null, "", null);
            messageRepo.add(m2);
        } catch (RuntimeException e) {
            System.out.println("\n=== INVALID MESSAGE ERROR ===");
            System.out.println(e.getCause().getMessage());
        }


        try {
            User s = new User("olga", "olga@mail.com", LocalDate.now());
            User r = new User("taras", "taras@mail.com", LocalDate.now());
            FriendRequest fr = new FriendRequest(s, r,
                    FriendRequest.Status.PENDING, LocalDateTime.now());
            requestRepo.add(fr);
        } catch (RuntimeException e) {
            System.out.println("Unexpected friend request error");
        }

        try {
            FriendRequest fr2 = new FriendRequest(null, null, null, null);
            requestRepo.add(fr2);
        } catch (RuntimeException e) {
            System.out.println("\n=== INVALID FRIEND REQUEST ERROR ===");
            System.out.println(e.getCause().getMessage());
        }

        logger.info(" Program finished");
    }
}
