package ua.repository;

import ua.model.Comment;
import java.util.List;
import java.util.logging.Logger;

public class CommentRepository extends GenericRepository<Comment> {

    private static final Logger logger = Logger.getLogger(CommentRepository.class.getName());

    public CommentRepository() {
        super(c -> c.user().username() + "#" + c.commentDate());
    }

    public List<Comment> sortByDate() {
        logger.info("Сортування коментарів за датою");
        return getAll().stream().sorted(Comment.byDate()).toList();
    }

    public List<Comment> sortByLength() {
        logger.info("Сортування коментарів за довжиною");
        return getAll().stream().sorted(Comment.byContentLength()).toList();
    }

    public List<Comment> sortByUser() {
        logger.info("Сортування коментарів за юзером");
        return getAll().stream().sorted(Comment.byUser()).toList();
    }

    public List<Comment> findByUser(String username) {
        logger.info("Пошук коментарів користувача: " + username);

        return getAll().stream()
                .filter(c -> c.user().username().equals(username))
                .toList();
    }

    public List<Comment> findByWord(String word) {
        logger.info("Пошук коментарів за словом: " + word);

        return getAll().stream()
                .filter(c -> c.content().toLowerCase().contains(word.toLowerCase()))
                .toList();
    }
}
