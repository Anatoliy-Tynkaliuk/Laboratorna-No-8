package ua.model;

import ua.util.Utils;
import java.time.LocalDateTime;
import java.util.Comparator;

public record Post(User user, String content, PostType type, LocalDateTime postDate)
        implements Comparable<Post> {

    public Post {
        Utils.validateString(content, "Post content");
    }

    public static Post create(User user, String content, PostType type) {
        return new Post(user, content, type, LocalDateTime.now());
    }

    @Override
    public int compareTo(Post o) {
        return this.postDate.compareTo(o.postDate());
    }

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
}
