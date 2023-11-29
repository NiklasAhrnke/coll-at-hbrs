package de.hbrs.inf.inf_se2_wise23_teamname_not_found;

import com.vaadin.flow.component.page.AppShellConfigurator;
import com.vaadin.flow.server.AppShellSettings;
import com.vaadin.flow.theme.Theme;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import org.springframework.context.annotation.Bean;
import java.sql.SQLException;
import org.h2.tools.Server;
import org.springframework.context.annotation.Profile;

import javax.print.attribute.standard.Severity;

@Theme("my-theme")
@SpringBootApplication
public class InfSe2Wise23TeamnameNotFoundApplication extends SpringBootServletInitializer implements AppShellConfigurator {

    public static void main(String[] args) {
        SpringApplication.run(InfSe2Wise23TeamnameNotFoundApplication.class, args);
    }

    @Profile("local")
    @Bean(initMethod = "start", destroyMethod = "stop")
    public Server inMemoryH2DatabaseaServer() throws SQLException {
        return Server.createTcpServer(
                "-tcp", "-tcpAllowOthers", "-tcpPort", "9090");
    }

    @Override
    public void configurePage(AppShellSettings settings) {
        settings.addFavIcon("icon", "static/images/Logo.png", "1200x1200");
        AppShellConfigurator.super.configurePage(settings);
    }
}
