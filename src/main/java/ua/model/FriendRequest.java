package ua.model;

import ua.exceptions.InvalidDataException;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.logging.Logger;

public record FriendRequest(User sender,
                            User receiver,
                            Status status,
                            LocalDateTime requestDate)
        implements Comparable<FriendRequest>, Validatable {

    private static final Logger logger = Logger.getLogger(FriendRequest.class.getName());

    public enum Status { PENDING, ACCEPTED, DECLINED }

    public FriendRequest {
        StringBuilder sb = new StringBuilder();

        if (sender == null) sb.append("sender: cannot be null; ");
        if (receiver == null) sb.append("receiver: cannot be null; ");
        if (status == null) sb.append("status: cannot be null; ");
        if (requestDate == null) sb.append("requestDate: cannot be null; ");

        if (sb.length() > 0) {
            logger.warning("FriendRequest validation failed: " + sb);
            throw new RuntimeException(new InvalidDataException(sb.toString()));
        }

        logger.info("FriendRequest created: " +
                sender.username() + " -> " + receiver.username() + " (" + status + ")");
    }

    public static FriendRequest create(User sender, User receiver) {
        return new FriendRequest(sender, receiver, Status.PENDING, LocalDateTime.now());
    }

    @Override
    public int compareTo(FriendRequest o) {
        return this.requestDate.compareTo(o.requestDate());
    }


    // --- COMPARATORS (УСІ ЗАЛИШЕНІ) ---

    public static Comparator<FriendRequest> byDate() {
        return Comparator.comparing(FriendRequest::requestDate);
    }

    public static Comparator<FriendRequest> byStatus() {
        return Comparator.comparing(fr -> fr.status().name());
    }

    public static Comparator<FriendRequest> bySender() {
        return Comparator.comparing(fr -> fr.sender().username(), String.CASE_INSENSITIVE_ORDER);
    }

    public static Comparator<FriendRequest> byReceiver() {
        return Comparator.comparing(fr -> fr.receiver().username(), String.CASE_INSENSITIVE_ORDER);
    }

    public static Comparator<FriendRequest> bySenderThenStatus() {
        return Comparator
                .comparing((FriendRequest fr) -> fr.sender().username(), String.CASE_INSENSITIVE_ORDER)
                .thenComparing(fr -> fr.status().name());
    }

    @Override
    public void validate() throws InvalidDataException {
        StringBuilder sb = new StringBuilder();

        if (sender == null) sb.append("sender: cannot be null; ");
        if (receiver == null) sb.append("receiver: cannot be null; ");
        if (status == null) sb.append("status: cannot be null; ");
        if (requestDate == null) sb.append("requestDate: cannot be null; ");

        if (sb.length() > 0)
            throw new InvalidDataException(sb.toString());
    }
}
