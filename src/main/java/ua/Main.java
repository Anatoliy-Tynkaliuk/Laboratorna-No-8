package ua;

import ua.io.SerializerService;
import ua.model.*;
import ua.repository.*;
import ua.exceptions.DataSerializationException;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.logging.Logger;


public class Main {

    private static final Logger logger = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) {

        logger.info("Старт програми");


        Properties props = new Properties();
        try (FileInputStream fis = new FileInputStream("src/main/resources/config.properties")) {
            props.load(fis);
            logger.info("config.properties успішно завантажено");
        } catch (IOException e) {
            logger.severe("Помилка читання config.properties: " + e.getMessage());
            return;
        }


        int count = Integer.parseInt(props.getProperty("generate.count", "3"));
        String usersJson = props.getProperty("json.users");
        String usersYaml = props.getProperty("yaml.users");

        String postsJson = props.getProperty("json.posts");
        String postsYaml = props.getProperty("yaml.posts");

        String commentsJson = props.getProperty("json.comments");
        String commentsYaml = props.getProperty("yaml.comments");

        String messagesJson = props.getProperty("json.messages");
        String messagesYaml = props.getProperty("yaml.messages");

        String requestsJson = props.getProperty("json.requests");
        String requestsYaml = props.getProperty("yaml.requests");


        UserRepository userRepo = new UserRepository();
        PostRepository postRepo = new PostRepository();
        CommentRepository commentRepo = new CommentRepository();
        MessageRepository messageRepo = new MessageRepository();
        FriendRequestRepository requestRepo = new FriendRequestRepository();

        logger.info("Репозиторії створено");


        for (int i = 1; i <= count; i++) {

            User u = new User("user" + i, "user" + i + "@gmail.com", LocalDate.now());
            userRepo.add(u);

            Post p = new Post(u, "Post " + i, PostType.TEXT, LocalDateTime.now());
            postRepo.add(p);

            Comment c = new Comment(u, "Comment " + i, LocalDateTime.now());
            commentRepo.add(c);

            Message m = new Message(
                    u,
                    new User("receiver" + i, "receiver" + i + "@gmail.com", LocalDate.now()),
                    "Message " + i,
                    LocalDateTime.now()
            );
            messageRepo.add(m);

            FriendRequest fr = new FriendRequest(
                    u,
                    new User("target" + i, "target" + i + "@gmail.com", LocalDate.now()),
                    FriendRequest.Status.PENDING,
                    LocalDateTime.now()
            );
            requestRepo.add(fr);
        }

        logger.info("Тестові об’єкти додано");


        try {
            SerializerService.saveToJson(usersJson, userRepo.getAll());
            SerializerService.saveToYaml(usersYaml, userRepo.getAll());

            SerializerService.saveToJson(postsJson, postRepo.getAll());
            SerializerService.saveToYaml(postsYaml, postRepo.getAll());

            SerializerService.saveToJson(commentsJson, commentRepo.getAll());
            SerializerService.saveToYaml(commentsYaml, commentRepo.getAll());

            SerializerService.saveToJson(messagesJson, messageRepo.getAll());
            SerializerService.saveToYaml(messagesYaml, messageRepo.getAll());

            SerializerService.saveToJson(requestsJson, requestRepo.getAll());
            SerializerService.saveToYaml(requestsYaml, requestRepo.getAll());

            logger.info("Серіалізація всіх репозиторіїв завершена");

        } catch (DataSerializationException e) {
            logger.severe("Помилка серіалізації: " + e.getMessage());
        }


        UserRepository userRepo2 = new UserRepository();
        PostRepository postRepo2 = new PostRepository();
        CommentRepository commentRepo2 = new CommentRepository();
        MessageRepository messageRepo2 = new MessageRepository();
        FriendRequestRepository requestRepo2 = new FriendRequestRepository();


        try {
            userRepo2.addAll(SerializerService.loadFromJson(usersJson, User.class));
            postRepo2.addAll(SerializerService.loadFromYaml(postsYaml, Post.class));
            commentRepo2.addAll(SerializerService.loadFromJson(commentsJson, Comment.class));
            messageRepo2.addAll(SerializerService.loadFromYaml(messagesYaml, Message.class));
            requestRepo2.addAll(SerializerService.loadFromJson(requestsJson, FriendRequest.class));

            logger.info("Десеріалізація всіх репозиторіїв завершена");

        } catch (DataSerializationException e) {
            logger.severe("Помилка десеріалізації: " + e.getMessage());
        }


        System.out.println("\n=== РЕЗУЛЬТАТИ ПОРІВНЯННЯ ===");

        System.out.println("Users   : " + userRepo.getAll().equals(userRepo2.getAll()));
        System.out.println("Posts   : " + postRepo.getAll().equals(postRepo2.getAll()));
        System.out.println("Comments: " + commentRepo.getAll().equals(commentRepo2.getAll()));
        System.out.println("Messages: " + messageRepo.getAll().equals(messageRepo2.getAll()));
        System.out.println("Requests: " + requestRepo.getAll().equals(requestRepo2.getAll()));

        logger.info("Порівняння завершено");

        System.out.println("\n=== ДЕМОНСТРАЦІЯ ВИНЯТКІВ ===");

        try {
            SerializerService.loadFromJson("file_which_does_not_exist.json", User.class);
        } catch (DataSerializationException e) {
            System.out.println("Помилка перехоплена правильно: " + e.getMessage());
        }


        logger.info("Програма завершена");
    }
}
