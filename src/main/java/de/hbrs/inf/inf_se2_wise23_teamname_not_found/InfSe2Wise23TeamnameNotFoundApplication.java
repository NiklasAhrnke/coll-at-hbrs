package de.hbrs.inf.inf_se2_wise23_teamname_not_found;

import com.vaadin.flow.component.page.AppShellConfigurator;
import com.vaadin.flow.server.AppShellSettings;
import com.vaadin.flow.theme.Theme;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

@Theme("my-theme")
@SpringBootApplication
public class InfSe2Wise23TeamnameNotFoundApplication extends SpringBootServletInitializer implements AppShellConfigurator {

    public static void main(String[] args) {
        SpringApplication.run(InfSe2Wise23TeamnameNotFoundApplication.class, args);
    }

    @Override
    public void configurePage(AppShellSettings settings) {
        settings.addFavIcon("icon", "static/images/Logo.png", "1200x1200");
        AppShellConfigurator.super.configurePage(settings);
    }
}
