package myproject.s29315tpo03entitymanager.service;

import myproject.s29315tpo03entitymanager.model.Entry;
import org.springframework.stereotype.Service;

import java.util.Scanner;

@Service
public class QuizService {

    private final EntryService entryService;
    private final Scanner scanner;

    public QuizService(EntryService entryService) {
        this.entryService = entryService;
        this.scanner = new Scanner(System.in);
    }

    public void runTest() {
        Entry randomEntry = entryService.getRandomEntry();
        if (randomEntry == null) {
            System.out.println("No entries in the dictionary!");
            return;
        }

        String shownWord = randomEntry.getRandomWord();
        String sourceLang;
        String correctAnswer1;
        String correctAnswer2;
        String targetLang1;
        String targetLang2;

        if (shownWord.equals(randomEntry.getPolish())) {
            sourceLang = "Polish";
            correctAnswer1 = randomEntry.getEnglish();
            correctAnswer2 = randomEntry.getGerman();
            targetLang1 = "English";
            targetLang2 = "German";
        } else if (shownWord.equals(randomEntry.getEnglish())) {
            sourceLang = "English";
            correctAnswer1 = randomEntry.getPolish();
            correctAnswer2 = randomEntry.getGerman();
            targetLang1 = "Polish";
            targetLang2 = "German";
        } else {
            sourceLang = "German";
            correctAnswer1 = randomEntry.getEnglish();
            correctAnswer2 = randomEntry.getPolish();
            targetLang1 = "English";
            targetLang2 = "Polish";
        }

        System.out.println("\nTranslate this " + sourceLang + " word: '" + shownWord + "'");
        System.out.println("Answer for " + targetLang1 + ":");
        String ans1 = scanner.nextLine().trim();
        System.out.println("Answer for " + targetLang2 + ":");
        String ans2 = scanner.nextLine().trim();

        if (ans1.equalsIgnoreCase(correctAnswer1) && ans2.equalsIgnoreCase(correctAnswer2)) {
            System.out.println("Bravo! Correct.");
        } else {
            System.out.println("Wrong! The correct answers are: "
                    + targetLang1 + " = " + correctAnswer1 + ", "
                    + targetLang2 + " = " + correctAnswer2);
        }
    }
}
