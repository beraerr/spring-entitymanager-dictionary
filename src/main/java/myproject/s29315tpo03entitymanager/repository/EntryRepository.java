package myproject.s29315tpo03entitymanager.repository;


import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import myproject.s29315tpo03entitymanager.model.Entry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class EntryRepository {

    private EntityManager em;

    @Autowired
    public EntryRepository(EntityManager em) {
        this.em = em;
    }

    @Transactional
    public void add(Entry entry) {
        em.persist(entry);
    }

    public List<Entry> getAll() {
        String jpql = "SELECT e FROM Entry e";
        return em.createQuery(jpql, Entry.class).getResultList();
    }

    public Entry findById(int id) {
        return em.find(Entry.class, id);
    }

    public void update(Entry entry) {
        em.merge(entry);
    }

    public void deleteById(int id) {
        Entry existing = em.find(Entry.class, id);
        em.remove(existing);
    }

    public long countAll() {
        return em.createQuery("SELECT COUNT(e) FROM Entry e", Long.class)
                .getSingleResult();
    }

    public List<Entry> searchByField(String field, String substring) {
        if (!List.of("polish", "english", "german").contains(field)) {
            throw new IllegalArgumentException("Unsupported field: " + field);
        }
        String jpql = "SELECT e FROM Entry e WHERE e." + field + " LIKE :sub";
        return em.createQuery(jpql, Entry.class)
                .setParameter("sub", "%" + substring + "%")
                .getResultList();
    }

    public List<Entry> sortByField(String field, boolean ascending) {
        String direction = ascending ? "ASC" : "DESC";
        String jpql = "SELECT e FROM Entry e ORDER BY e." + field + " " + direction;
        return em.createQuery(jpql, Entry.class).getResultList();
    }
}
