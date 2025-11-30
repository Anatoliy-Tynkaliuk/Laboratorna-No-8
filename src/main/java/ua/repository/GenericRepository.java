package ua.repository;

import ua.exceptions.InvalidDataException;
import ua.model.Validatable;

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
        logger.info("Attempting to add object: " + obj);

        // VALIDATION
        if (obj instanceof Validatable v) {
            try {
                v.validate();
            } catch (InvalidDataException e) {
                logger.warning("Validation failed while adding object: " + e.getMessage());
                throw new RuntimeException(e);
            }
        }

        String id = extractor.extract(obj);

        if (storage.containsKey(id)) {
            logger.warning("Duplicate detected! Object with identity '" + id + "' already exists.");
            return;
        }

        storage.put(id, obj);
        logger.info("Object added successfully with identity: " + id);
    }

    public void remove(T obj) {
        logger.info("Removing object: " + obj);
        String id = extractor.extract(obj);
        storage.remove(id);
        logger.info("Object removed with identity: " + id);
    }

    public void addAll(List<T> list) {
        logger.info("Attempting to add " + list.size() + " objects via addAll()");

        for (T obj : list) {
            this.add(obj);
        }

        logger.info("addAll() completed for " + list.size() + " objects");
    }

    public List<T> getAll() {
        return new ArrayList<>(storage.values());
    }

    public T findByIdentity(String id) {
        logger.info("Searching object by identity: " + id);
        return storage.get(id);
    }

    public List<T> sortByIdentity(String order) {
        logger.info("Sorting by identity: " + order);

        Comparator<T> cmp = Comparator.comparing(extractor::extract);

        if ("desc".equalsIgnoreCase(order))
            cmp = cmp.reversed();

        return storage.values()
                .stream()
                .sorted(cmp)
                .toList();
    }
}
