package myproject.s29315tpo03entitymanager.controller;

import myproject.s29315tpo03entitymanager.model.Entry;
import myproject.s29315tpo03entitymanager.service.EntryService;
import myproject.s29315tpo03entitymanager.service.QuizService;
import myproject.s29315tpo03entitymanager.service.display.DisplayService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Scanner;

@Component
public class FlashcardsController {

    private final EntryService entryService;
    private final DisplayService displayService;
    private final QuizService quizService;
    private final Scanner scanner = new Scanner(System.in);

    @Autowired
    public FlashcardsController(EntryService entryService, DisplayService displayService, QuizService quizService) {
        this.entryService = entryService;
        this.displayService = displayService;
        this.quizService = quizService;
    }

    public void run() {
        while (true) {
            System.out.println();
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> addNewWord();
                case "2" -> displayWords();
                case "3" -> quizService.runTest();
                case "4" -> searchWords();
                case "5" -> sortWords();
                case "6" -> updateWord();
                case "7" -> deleteWord();
                case "8" -> {
                    System.out.println("Exiting...");
                    System.exit(0);
                    return;
                }
                default -> System.out.println("Unknown option: " + choice);
            }
        }
    }

    private void printMenu() {
        System.out.println("=== OPTIONS ===");
        System.out.println("1) Add word");
        System.out.println("2) Display words");
        System.out.println("3) Run test");
        System.out.println("4) Search");
        System.out.println("5) Sort words");
        System.out.println("6) Update word");
        System.out.println("7) Delete word");
        System.out.println("8) Exit");
        System.out.print("What's your choice: ");
    }

    private void addNewWord() {
        System.out.println("Enter Polish word: ");
        String pol = scanner.nextLine();
        System.out.println("Enter English word: ");
        String eng = scanner.nextLine();
        System.out.println("Enter German word: ");
        String ger = scanner.nextLine();
        entryService.addEntry(pol, eng, ger);
    }

    private void displayWords() {
        List<Entry> entries = entryService.getAllEntries();
        System.out.println("--- Current Dictionary ---");
        displayService.display(entries);
    }

    private void searchWords() {
        System.out.println("Search in which language? (polish/english/german):");
        String field = scanner.nextLine().toLowerCase();

        System.out.println("Enter word:");
        String sub = scanner.nextLine();

        try {
            List<Entry> found = entryService.search(field, sub);
            displayService.display(found);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }


    private void sortWords() {
        System.out.println("Sort by which field? (polish, english, german):");
        String field = scanner.nextLine().toLowerCase();

        System.out.println("Ascending? (yes/no):");
        String ans = scanner.nextLine().toLowerCase();
        boolean asc = ans.startsWith("y");

        List<Entry> sorted = entryService.sortByField(field, asc);
        displayService.display(sorted);
    }

    private void updateWord() {
        System.out.println("Enter ID to update:");
        int id = Integer.parseInt(scanner.nextLine());

        System.out.println("New Polish (blank=keep same):");
        String newPol = scanner.nextLine();

        System.out.println("New English (blank=keep same):");
        String newEng = scanner.nextLine();

        System.out.println("New German (blank=keep same):");
        String newGer = scanner.nextLine();

        boolean success = entryService.updateEntry(id, newPol, newEng, newGer);

        if (success) {
            System.out.println("Updated.");
        } else {
            System.out.println("No entry found with ID=" + id);
        }
    }

    private void deleteWord() {
        System.out.println("Enter ID to delete:");
        String idStr = scanner.nextLine();
        int id = Integer.parseInt(idStr);
        entryService.deleteById(id);
        System.out.println("If ID existed, it has been deleted.");
    }
}
