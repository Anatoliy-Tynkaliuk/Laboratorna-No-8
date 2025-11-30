package ua.model;

import ua.exceptions.InvalidDataException;
import ua.util.Utils;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.logging.Logger;

public record Message(User sender,
                      User receiver,
                      String content,
                      LocalDateTime sentDate)
        implements Comparable<Message>, Validatable {

    private static final Logger logger = Logger.getLogger(Message.class.getName());

    public Message {
        StringBuilder sb = new StringBuilder();

        if (sender == null) sb.append("sender: cannot be null; ");
        if (receiver == null) sb.append("receiver: cannot be null; ");
        if (content == null || content.isBlank()) sb.append("content: cannot be empty; ");
        if (sentDate == null) sb.append("sentDate: cannot be null; ");

        if (sb.length() > 0) {
            logger.warning("Message validation failed: " + sb);
            throw new RuntimeException(new InvalidDataException(sb.toString()));
        }

        logger.info("Message created: " + sender.username() + " -> " + receiver.username());
    }

    public static Message create(User sender, User receiver, String content) {
        return new Message(sender, receiver, content, LocalDateTime.now());
    }

    @Override
    public int compareTo(Message o) {
        return this.sentDate.compareTo(o.sentDate());
    }


    // --- COMPARATORS (УСІ ЗАЛИШЕНІ) ---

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

    @Override
    public void validate() throws InvalidDataException {
        StringBuilder sb = new StringBuilder();

        if (sender == null) sb.append("sender: cannot be null; ");
        if (receiver == null) sb.append("receiver: cannot be null; ");
        if (content == null || content.isBlank()) sb.append("content: cannot be empty; ");
        if (sentDate == null) sb.append("sentDate: cannot be null; ");

        if (sb.length() > 0)
            throw new InvalidDataException(sb.toString());
    }
}
