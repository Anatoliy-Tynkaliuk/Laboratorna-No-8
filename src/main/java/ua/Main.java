package ua;

import ua.model.*;
import ua.repository.*;

import java.time.LocalDateTime;
import java.util.logging.Logger;

public class Main {

    private static final Logger logger = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) {

        logger.info("Старт програми.");


        UserRepository users = new UserRepository();
        PostRepository posts = new PostRepository();
        CommentRepository comments = new CommentRepository();
        MessageRepository messages = new MessageRepository();
        FriendRequestRepository requests = new FriendRequestRepository();


        User alex = User.create("alex", "alex@gmail.com");
        User bob = User.create("ivan", "ivan@yahoo.com");
        User kate = User.create("kate", "kate@gmail.com");

        users.add(alex);
        users.add(bob);
        users.add(kate);

        posts.add(new Post(alex, "Hello world", PostType.TEXT, LocalDateTime.now()));
        posts.add(new Post(bob, "Beautiful sunset", PostType.IMAGE, LocalDateTime.now()));
        posts.add(new Post(alex, "Java Stream API example", PostType.TEXT, LocalDateTime.now()));

        comments.add(new Comment(alex, "This is cool!", LocalDateTime.now()));
        comments.add(new Comment(bob, "Nice work!", LocalDateTime.now()));
        comments.add(new Comment(alex, "Cool project!", LocalDateTime.now()));

        messages.add(new Message(alex, bob, "Hi Ivan!", LocalDateTime.now()));
        messages.add(new Message(bob, alex, "Hello Alex!", LocalDateTime.now()));
        messages.add(new Message(kate, alex, "Hi Alex!", LocalDateTime.now()));

        requests.add(new FriendRequest(alex, bob, FriendRequest.Status.PENDING, LocalDateTime.now()));
        requests.add(new FriendRequest(bob, kate, FriendRequest.Status.ACCEPTED, LocalDateTime.now()));


        System.out.println("\nПошук користувачів з доменом gmail.com:");
        users.findByEmailDomain("gmail.com")
                .forEach(System.out::println);

        System.out.println("\nПошук коментарів, що містять слово 'cool':");
        comments.findByWord("cool")
                .forEach(System.out::println);

        System.out.println("\nПошук повідомлень від користувача alex:");
        messages.findBySender("alex")
                .forEach(System.out::println);


        System.out.println("\nОб'єднання username у рядок:");
        String usernames = users.concatenateUsernames();
        System.out.println(usernames);


        System.out.println("\nПорівняння stream та parallelStream:");

        long start1 = System.nanoTime();
        users.getAll().stream().filter(u -> u.username().length() > 2).toList();
        long end1 = System.nanoTime();

        long start2 = System.nanoTime();
        users.getAll().parallelStream().filter(u -> u.username().length() > 2).toList();
        long end2 = System.nanoTime();

        System.out.println("Stream time = " + (end1 - start1));
        System.out.println("ParallelStream time = " + (end2 - start2));


        logger.info("Програма завершена.");
    }
}
