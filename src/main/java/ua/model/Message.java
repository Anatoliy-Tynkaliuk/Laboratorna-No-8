package ua.model;

import ua.util.Utils;
import java.time.LocalDateTime;
import java.util.Comparator;

public record Message(User sender, User receiver, String content, LocalDateTime sentDate)
        implements Comparable<Message> {

    public Message {
        Utils.validateString(content, "Message content");
    }

    public static Message create(User sender, User receiver, String content) {
        return new Message(sender, receiver, content, LocalDateTime.now());
    }

    @Override
    public int compareTo(Message o) {
        return this.sentDate.compareTo(o.sentDate());
    }


    public static Comparator<Message> bySender() {
        return Comparator.comparing(m -> m.sender().username(), String.CASE_INSENSITIVE_ORDER);
    }

    public static Comparator<Message> byReceiver() {
        return Comparator.comparing(m -> m.receiver().username(), String.CASE_INSENSITIVE_ORDER);
    }

    public static Comparator<Message> byContentLength() {
        return Comparator.comparingInt(m -> m.content().length());
    }

    public static Comparator<Message> bySenderThenReceiver() {
        return Comparator
                .comparing((Message m) -> m.sender().username(), String.CASE_INSENSITIVE_ORDER)
                .thenComparing(m -> m.receiver().username(), String.CASE_INSENSITIVE_ORDER);
    }
}
