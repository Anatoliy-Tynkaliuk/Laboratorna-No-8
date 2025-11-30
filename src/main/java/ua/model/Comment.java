package ua.model;

import ua.exceptions.InvalidDataException;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.logging.Logger;

public record Comment(User user, String content, LocalDateTime commentDate)
        implements Comparable<Comment>, Validatable {

    private static final Logger logger = Logger.getLogger(Comment.class.getName());

    public Comment {
        StringBuilder sb = new StringBuilder();

        if (user == null) sb.append("user: cannot be null; ");
        if (content == null || content.isBlank()) sb.append("content: cannot be empty; ");
        if (commentDate == null) sb.append("commentDate: cannot be null; ");

        if (sb.length() > 0) {
            logger.warning("Comment validation failed: " + sb);
            throw new RuntimeException(new InvalidDataException(sb.toString()));
        }

        logger.info("Comment created: " + content);
    }

    public static Comment create(User user, String content) {
        return new Comment(user, content, LocalDateTime.now());
    }

    @Override
    public int compareTo(Comment o) {
        return this.commentDate.compareTo(o.commentDate());
    }

    // --- COMPARATORS ---
    public static Comparator<Comment> byDate() {
        return Comparator.comparing(Comment::commentDate);
    }

    public static Comparator<Comment> byContentLength() {
        return Comparator.comparingInt(c -> c.content().length());
    }

    public static Comparator<Comment> byUser() {
        return Comparator.comparing(c -> c.user().username(), String.CASE_INSENSITIVE_ORDER);
    }

    public static Comparator<Comment> byUserThenDate() {
        return Comparator
                .comparing((Comment c) -> c.user().username(), String.CASE_INSENSITIVE_ORDER)
                .thenComparing(Comment::commentDate);
    }

    @Override
    public void validate() throws InvalidDataException {
        StringBuilder sb = new StringBuilder();

        if (user == null) sb.append("user: cannot be null; ");
        if (content == null || content.isBlank()) sb.append("content: cannot be empty; ");
        if (commentDate == null) sb.append("commentDate: cannot be null; ");

        if (sb.length() > 0)
            throw new InvalidDataException(sb.toString());
    }
}
