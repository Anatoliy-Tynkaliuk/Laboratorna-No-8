package ua.repository;

import java.util.*;
import java.util.logging.Logger;

public class GenericRepository<T> {

    private static final Logger logger = Logger.getLogger(GenericRepository.class.getName());

    private final Map<String, T> storage = new HashMap<>();
    private final IdentityExtractor<T> extractor;

    public GenericRepository(IdentityExtractor<T> extractor) {
        this.extractor = extractor;
    }

    public void add(T obj) {
        String id = extractor.extract(obj);

        if (storage.containsKey(id)) {
            logger.warning("Дублікат! Об'єкт з identity '" + id + "' вже існує.");
            return;
        }

        storage.put(id, obj);
        logger.info("Додано об'єкт з identity: " + id);
    }

    public void remove(T obj) {
        String id = extractor.extract(obj);
        storage.remove(id);
        logger.info("Видалено об'єкт з identity: " + id);
    }

    public void addAll(List<T> list) {
        for (T obj : list) {
            add(obj); // використовує extractor, перевірку дублікатів + логування
        }
        logger.info("Додано " + list.size() + " об'єктів через addAll()");
    }



    public List<T> getAll() {
        return new ArrayList<>(storage.values());
    }


    public T findByIdentity(String id) {
        logger.info("Пошук об'єкта з identity: " + id);
        return storage.get(id);
    }

    public List<T> sortByIdentity(String order) {
        logger.info("Сортування за identity у порядку: " + order);

        Comparator<T> cmp = Comparator.comparing(extractor::extract);

        if ("desc".equalsIgnoreCase(order)) cmp = cmp.reversed();

        return storage.values()
                .stream()
                .sorted(cmp)
                .toList();
    }
}