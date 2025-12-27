package myproject.s29315tpo03entitymanager.service.display;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("capital")
public class CapitalFormatter implements WordFormatter {

    @Override
    public String format(String word) {
        return word.toUpperCase();
    }
}