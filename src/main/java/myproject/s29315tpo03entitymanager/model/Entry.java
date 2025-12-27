package myproject.s29315tpo03entitymanager.model;

import jakarta.persistence.*;

@Entity
@Table(name = "entry")
public class Entry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "polish_word")
    private String polish;

    @Column(name = "english_word")
    private String english;

    @Column(name = "german_word")
    private String german;

    public Entry() {
    }

    public Entry(String polish, String english, String german) {
        this.polish = polish;
        this.english = english;
        this.german = german;
    }

    public String getRandomWord() {
        int randomIndex = (int) (Math.random() * 3);
        return switch (randomIndex) {
            case 0 -> polish;
            case 1 -> english;
            case 2 -> german;
            default -> "";
        };
    }


    public int getId() {return id;}

    public String getPolish() {return polish;}

    public void setPolish(String polish) {
        this.polish = polish;
    }

    public String getEnglish() {
        return english;
    }

    public void setEnglish(String english) {
        this.english = english;
    }

    public String getGerman() {
        return german;
    }

    public void setGerman(String german) {
        this.german = german;
    }
}
