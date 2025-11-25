package ua.repository;

import ua.model.Message;
import java.util.List;
import java.util.logging.Logger;

public class MessageRepository extends GenericRepository<Message> {

    private static final Logger logger = Logger.getLogger(MessageRepository.class.getName());

    public MessageRepository() {
        super(m -> m.sender().username() + "->" + m.receiver().username() + "#" + m.sentDate());
    }

    public List<Message> sortBySender() {
        logger.info("Сортування повідомлень за відправником");
        return getAll().stream().sorted(Message.bySender()).toList();
    }

    public List<Message> sortByReceiver() {
        logger.info("Сортування повідомлень за отримувачем");
        return getAll().stream().sorted(Message.byReceiver()).toList();
    }

    public List<Message> sortByContentLength() {
        logger.info("Сортування повідомлень за довжиною тексту");
        return getAll().stream().sorted(Message.byContentLength()).toList();
    }

    public List<Message> findBySender(String username) {
        logger.info("Пошук повідомлень від: " + username);

        return getAll().stream()
                .filter(m -> m.sender().username().equals(username))
                .toList();
    }

    public List<Message> findByReceiver(String username) {
        logger.info("Пошук повідомлень до: " + username);

        return getAll().stream()
                .filter(m -> m.receiver().username().equals(username))
                .toList();
    }
}
