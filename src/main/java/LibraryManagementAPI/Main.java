package LibraryManagementAPI;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "LibraryManagementApi")
public class Main {
    public static void main(String[] args) {
        SpringApplication.run(Main.class,args);
    }
}

