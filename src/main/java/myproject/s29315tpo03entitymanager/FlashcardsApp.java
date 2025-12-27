package myproject.s29315tpo03entitymanager;

import myproject.s29315tpo03entitymanager.controller.FlashcardsController;
import myproject.s29315tpo03entitymanager.service.InitialDatabaseService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class FlashcardsApp {

    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(FlashcardsApp.class, args);

        InitialDatabaseService initialDatabaseService = context.getBean(InitialDatabaseService.class);
        initialDatabaseService.initDatabase();

        FlashcardsController controller = context.getBean(FlashcardsController.class);
        controller.run();
    }
}
