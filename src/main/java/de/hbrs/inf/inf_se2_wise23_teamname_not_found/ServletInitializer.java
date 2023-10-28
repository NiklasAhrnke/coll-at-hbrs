package de.hbrs.inf.inf_se2_wise23_teamname_not_found;

import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

public class ServletInitializer extends SpringBootServletInitializer {

    @Override
    protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
        return application.sources(InfSe2Wise23TeamnameNotFoundApplication.class);
    }
}
