package de.hbrs.inf.inf_se2_wise23_teamname_not_found;

import com.vaadin.flow.i18n.I18NProvider;
import com.vaadin.flow.spring.security.VaadinWebSecurity;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.factories.DelegatingPasswordEncoderFactory;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.services.TranslationProvider;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.LoginView;
import org.springframework.boot.autoconfigure.security.servlet.PathRequest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.provisioning.UserDetailsManager;

@Configuration
@EnableWebSecurity
public class WebSecurityConfig extends VaadinWebSecurity {

    @Override
    protected void configure(HttpSecurity http) throws Exception {
        http.authorizeRequests((auth -> auth
                .requestMatchers(PathRequest.toH2Console()).permitAll()
        ));
        http.csrf().disable();
        http.headers().frameOptions().disable();
        /*
        http.authorizeRequests()
                .antMatchers("/static/images/**").permitAll();
        super.configure(http);
        this.setLoginView(http, LoginView.class);

        http.sessionManagement()
                .sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED)
                .sessionFixation().migrateSession();


         */
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return DelegatingPasswordEncoderFactory.createDelegatingPasswordEncoder();
    }

    @Bean
    public I18NProvider i18NProvider() {
        return new TranslationProvider();
    }

    @Bean
    public UserDetailsManager userDetailsManager() {
        return new InMemoryUserDetailsManager();
    }
}
