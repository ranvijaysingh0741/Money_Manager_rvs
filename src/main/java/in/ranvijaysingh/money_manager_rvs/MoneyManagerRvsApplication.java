package in.ranvijaysingh.money_manager_rvs;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class MoneyManagerRvsApplication {

    public static void main(String[] args) {
        SpringApplication.run(MoneyManagerRvsApplication.class, args);
    }

}
