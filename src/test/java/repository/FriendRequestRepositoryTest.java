package ua.repository;

import org.junit.jupiter.api.Test;
import ua.model.*;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class FriendRequestRepositoryTest {

    @Test
    void testSortByDate() {
        FriendRequestRepository repo = new FriendRequestRepository();

        User a = User.create("alex", "a@mail.com");
        User b = User.create("ivan", "i@mail.com");

        FriendRequest r1 = new FriendRequest(a, b, FriendRequest.Status.PENDING,
                LocalDateTime.of(2024,1,1,10,0));

        FriendRequest r2 = new FriendRequest(a, b, FriendRequest.Status.PENDING,
                LocalDateTime.of(2024,1,1,12,0));

        repo.add(r1);
        repo.add(r2);

        List<FriendRequest> sorted = repo.sortByDate();

        assertEquals(r1.requestDate(), sorted.get(0).requestDate());
    }

    @Test
    void testSortByStatus() {
        FriendRequestRepository repo = new FriendRequestRepository();
        User a = User.create("alex", "a@mail.com");
        User b = User.create("ivan", "i@mail.com");

        repo.add(new FriendRequest(a,b, FriendRequest.Status.DECLINED, LocalDateTime.now()));
        repo.add(new FriendRequest(a,b, FriendRequest.Status.ACCEPTED, LocalDateTime.now()));

        List<FriendRequest> sorted = repo.sortByStatus();

        assertEquals(FriendRequest.Status.ACCEPTED, sorted.get(0).status());
    }

    @Test
    void testSortBySender() {
        FriendRequestRepository repo = new FriendRequestRepository();

        User a = User.create("alex", "a@mail.com");
        User b = User.create("ivan",  "i@mail.com");

        repo.add(FriendRequest.create(b, a));
        repo.add(FriendRequest.create(a, b));

        List<FriendRequest> sorted = repo.sortBySender();

        assertEquals("alex", sorted.get(0).sender().username());
    }

    @Test
    void testFindByStatus() {
        FriendRequestRepository repo = new FriendRequestRepository();

        User a = User.create("alex", "a@mail.com");
        User b = User.create("ivan", "i@mail.com");

        repo.add(new FriendRequest(a, b, FriendRequest.Status.PENDING, LocalDateTime.now()));
        repo.add(new FriendRequest(b, a, FriendRequest.Status.ACCEPTED, LocalDateTime.now()));

        var pending = repo.findByStatus(FriendRequest.Status.PENDING);

        assertEquals(1, pending.size());
        assertEquals(FriendRequest.Status.PENDING, pending.get(0).status());
    }
}
