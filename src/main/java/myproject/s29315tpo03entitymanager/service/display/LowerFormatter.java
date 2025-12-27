package myproject.s29315tpo03entitymanager.service.display;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("lower")
public class LowerFormatter implements WordFormatter {

    @Override
    public String format(String word) {
        return word.toLowerCase();
    }
}

