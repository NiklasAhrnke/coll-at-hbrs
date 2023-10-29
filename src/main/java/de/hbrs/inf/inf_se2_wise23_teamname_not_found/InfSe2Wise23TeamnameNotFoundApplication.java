package de.hbrs.inf.inf_se2_wise23_teamname_not_found;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class InfSe2Wise23TeamnameNotFoundApplication {

    public static void main(String[] args) {
        SpringApplication.run(InfSe2Wise23TeamnameNotFoundApplication.class, args);
    }

    @GetMapping("/hello")
    public String hello(@RequestParam(value = "name", defaultValue = "World") String name) {
        return String.format("%s # Hello %s! #", Runtime.version(), name);
    }
}
