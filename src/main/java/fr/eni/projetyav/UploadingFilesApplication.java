package fr.eni.projetyav;

import fr.eni.projetyav.bll.StorageManager;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.context.annotation.Bean;

public class UploadingFilesApplication {

    public static void main (String[] args) {
        SpringApplication.run(UploadingFilesApplication.class, args);
    }

    @Bean
    CommandLineRunner init (StorageManager storageManager){
        return (args) -> {
            storageManager.deleteAll();
            storageManager.init();
        };
    }
}
