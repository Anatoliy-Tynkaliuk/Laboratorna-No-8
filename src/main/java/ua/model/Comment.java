package ua.model;

import ua.util.Utils;
import java.time.LocalDateTime;
import java.util.Comparator;

public record Comment(User user, String content, LocalDateTime commentDate)
        implements Comparable<Comment> {

    public Comment {
        Utils.validateString(content, "Comment content");
    }

    public static Comment create(User user, String content) {
        return new Comment(user, content, LocalDateTime.now());
    }

    @Override
    public int compareTo(Comment o) {
        return this.commentDate.compareTo(o.commentDate());
    }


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
}
