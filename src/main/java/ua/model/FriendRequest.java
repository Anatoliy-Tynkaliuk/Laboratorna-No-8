package ua.model;

import java.time.LocalDateTime;
import java.util.Comparator;

public record FriendRequest(User sender, User receiver, Status status, LocalDateTime requestDate)
        implements Comparable<FriendRequest> {

    public enum Status { PENDING, ACCEPTED, DECLINED }

    public static FriendRequest create(User sender, User receiver) {
        return new FriendRequest(sender, receiver, Status.PENDING, LocalDateTime.now());
    }

    @Override
    public int compareTo(FriendRequest o) {
        return this.requestDate.compareTo(o.requestDate());
    }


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
}
