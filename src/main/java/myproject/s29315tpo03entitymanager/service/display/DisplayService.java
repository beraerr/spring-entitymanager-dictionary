package myproject.s29315tpo03entitymanager.service.display;

import myproject.s29315tpo03entitymanager.model.Entry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DisplayService {

    private final WordFormatter formatter;

    @Autowired
    public DisplayService(WordFormatter formatter) {
        this.formatter = formatter;
    }

    public void display(List<Entry> entries) {
        for (Entry e : entries) {
            String pol = formatter.format(e.getPolish());
            String eng = formatter.format(e.getEnglish());
            String ger = formatter.format(e.getGerman());
            System.out.println(pol + " - " + eng + " - " + ger);
        }
    }
}
