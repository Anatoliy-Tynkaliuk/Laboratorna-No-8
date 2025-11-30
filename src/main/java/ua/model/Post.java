package ua.model;

import ua.exceptions.InvalidDataException;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.logging.Logger;

public record Post(User user, String content, PostType type, LocalDateTime postDate)
        implements Comparable<Post>, Validatable {

    private static final Logger logger = Logger.getLogger(Post.class.getName());

    public Post {
        StringBuilder sb = new StringBuilder();

        if (user == null) sb.append("user: cannot be null; ");
        if (content == null || content.isBlank()) sb.append("content: cannot be empty; ");
        if (type == null) sb.append("type: cannot be null; ");
        if (postDate == null) sb.append("postDate: cannot be null; ");

        if (sb.length() > 0) {
            logger.warning("Post validation failed: " + sb);
            throw new RuntimeException(new InvalidDataException(sb.toString()));
        }

        logger.info("Post created successfully for user " + user.username());
    }

    public static Post create(User user, String content, PostType type) {
        return new Post(user, content, type, LocalDateTime.now());
    }

    @Override
    public int compareTo(Post o) {
        return this.postDate.compareTo(o.postDate());
    }

    // --- COMPARATORS (НЕ ЗМІНЕНО) ---
    public static Comparator<Post> byDate() {
        return Comparator.comparing(Post::postDate);
    }

    public static Comparator<Post> byContentLength() {
        return Comparator.comparingInt(p -> p.content().length());
    }

    public static Comparator<Post> byPostType() {
        return Comparator.comparing(p -> p.type().name());
    }

    public static Comparator<Post> byUserThenDate() {
        return Comparator
                .comparing((Post p) -> p.user().username(), String.CASE_INSENSITIVE_ORDER)
                .thenComparing(Post::postDate);
    }

    @Override
    public void validate() throws InvalidDataException {
        StringBuilder sb = new StringBuilder();

        if (user == null) sb.append("user: cannot be null; ");
        if (content == null || content.isBlank()) sb.append("content: cannot be empty; ");
        if (type == null) sb.append("type: cannot be null; ");
        if (postDate == null) sb.append("postDate: cannot be null; ");

        if (sb.length() > 0)
            throw new InvalidDataException(sb.toString());
    }
}
