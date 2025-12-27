package myproject.s29315tpo03entitymanager.service;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;

@Service
public class InitialDatabaseService {

    private final EntryService entryService;

    public InitialDatabaseService(EntryService entryService) {
        this.entryService = entryService;
    }

    @Transactional
    public void initDatabase() {
        if (entryService.isEmpty()) {
            createInitialEntries();
        } else {
            System.out.println("Database already contains entries. Skipping initialization.");
        }
    }

    private void createInitialEntries() {
        List<String[]> words = Arrays.asList(
                new String[]{"dom", "house", "Haus"},
                new String[]{"chleb", "bread", "Brot"},
                new String[]{"woda", "water", "Wasser"},
                new String[]{"kot", "cat", "Katze"},
                new String[]{"pies", "dog", "Hund"},
                new String[]{"książka", "book", "Buch"},
                new String[]{"duży", "big", "groß"},
                new String[]{"mały", "small", "klein"},
                new String[]{"dobry", "good", "gut"},
                new String[]{"zły", "bad", "schlecht"},
                new String[]{"dziękuję", "thank you", "danke"},
                new String[]{"proszę", "please", "bitte"},
                new String[]{"przepraszam", "sorry", "entschuldigung"}
        );

        for (String[] wordSet : words) {
            entryService.addEntry(wordSet[0], wordSet[1], wordSet[2]);
        }
    }
}