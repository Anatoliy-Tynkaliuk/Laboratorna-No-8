package ua.repository;

import ua.model.FriendRequest;

import java.util.List;
import java.util.logging.Logger;

public class FriendRequestRepository extends GenericRepository<FriendRequest> {

    private static final Logger logger =
            Logger.getLogger(FriendRequestRepository.class.getName());

    public FriendRequestRepository() {
        super(fr -> fr.sender().username() + "->" + fr.receiver().username());
    }

    public List<FriendRequest> sortByDate() {
        logger.info("Сортування заявок за датою");
        return getAll().stream().sorted(FriendRequest.byDate()).toList();
    }

    public List<FriendRequest> sortByStatus() {
        logger.info("Сортування заявок за статусом");
        return getAll().stream().sorted(FriendRequest.byStatus()).toList();
    }

    public List<FriendRequest> sortBySender() {
        logger.info("Сортування заявок за відправником");
        return getAll().stream().sorted(FriendRequest.bySender()).toList();
    }

    public List<FriendRequest> findByStatus(FriendRequest.Status status) {
        logger.info("Пошук реквестів зі статусом: " + status);

        return getAll().stream()
                .filter(r -> r.status() == status)
                .toList();
    }
}
