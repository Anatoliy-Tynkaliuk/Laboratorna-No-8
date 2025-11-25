package ua.repository;

import ua.model.Post;
import ua.model.PostType;
import java.util.List;
import java.util.logging.Logger;

public class PostRepository extends GenericRepository<Post> {

    private static final Logger logger = Logger.getLogger(PostRepository.class.getName());

    public PostRepository() {
        super(p -> p.user().username() + "#" + p.postDate());
    }

    public List<Post> sortByDate() {
        logger.info("Сортування постів за датою");
        return getAll().stream().sorted(Post.byDate()).toList();
    }

    public List<Post> sortByContentLength() {
        logger.info("Сортування постів за довжиною контенту");
        return getAll().stream().sorted(Post.byContentLength()).toList();
    }

    public List<Post> sortByType() {
        logger.info("Сортування постів за типом");
        return getAll().stream().sorted(Post.byPostType()).toList();
    }

    public List<Post> findByType(PostType type) {
        logger.info("Пошук постів за типом: " + type);

        return getAll().stream()
                .filter(p -> p.type() == type)
                .toList();
    }

    public List<Post> findByKeyword(String keyword) {
        logger.info("Пошук постів за ключовим словом: " + keyword);

        return getAll().stream()
                .filter(p -> p.content().toLowerCase().contains(keyword.toLowerCase()))
                .toList();
    }
}
