package myproject.s29315tpo03entitymanager.service;

import myproject.s29315tpo03entitymanager.model.Entry;
import myproject.s29315tpo03entitymanager.repository.EntryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Random;

@Service
public class EntryService {

    private final EntryRepository entryRepository;

    public EntryService(EntryRepository entryRepository) {
        this.entryRepository = entryRepository;
    }

    @Transactional
    public void addEntry(String pol, String eng, String ger) {
        Entry entry = new Entry(pol, eng, ger);
        entryRepository.add(entry);
    }

    @Transactional
    public List<Entry> getAllEntries() {
        return entryRepository.getAll();
    }

    @Transactional
    public Entry getRandomEntry() {
        List<Entry> all = entryRepository.getAll();
        int r = new Random().nextInt(all.size());
        return all.get(r);
    }

    @Transactional
    public Entry findById(int id) {
        return entryRepository.findById(id);
    }

    @Transactional
    public boolean updateEntry(int id, String newPolish, String newEnglish, String newGerman) {
        Entry entry = entryRepository.findById(id);
        if (entry == null) return false;

        if (newPolish != null && !newPolish.isBlank()) entry.setPolish(newPolish);
        if (newEnglish != null && !newEnglish.isBlank()) entry.setEnglish(newEnglish);
        if (newGerman != null && !newGerman.isBlank()) entry.setGerman(newGerman);

        entryRepository.update(entry);
        return true;
    }

    @Transactional
    public void deleteById(int id) {
        entryRepository.deleteById(id);
    }

    @Transactional
    public boolean isEmpty() {
        return entryRepository.countAll() == 0;
    }

    @Transactional
    public List<Entry> search(String field, String substring) {
        return entryRepository.searchByField(field, substring);
    }


    @Transactional
    public List<Entry> sortByField(String field, boolean ascending) {
        return entryRepository.sortByField(field, ascending);
    }
}
