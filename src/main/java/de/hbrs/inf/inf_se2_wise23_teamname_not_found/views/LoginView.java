package de.hbrs.inf.inf_se2_wise23_teamname_not_found.views;

import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.login.LoginForm;
import com.vaadin.flow.component.login.LoginI18n;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.HasDynamicTitle;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.server.auth.AnonymousAllowed;

@Route("login")
@AnonymousAllowed
public class LoginView extends VerticalLayout implements HasDynamicTitle {

    @Override
    public String getPageTitle() {
        return this.getTranslation("view.login.title");
    }

    public LoginView() {
        LoginForm loginForm = new LoginForm();
        LoginI18n i18n = LoginI18n.createDefault();
        LoginI18n.Form form = i18n.getForm();

        loginForm.getElement().getThemeList().add("dark");

        setJustifyContentMode(JustifyContentMode.CENTER);
        setAlignItems(Alignment.CENTER);

        form.setTitle(this.getTranslation("view.login.title"));

        form.setUsername(this.getTranslation("view.login.username"));
        form.setPassword(this.getTranslation("view.login.password"));

        form.setSubmit(this.getTranslation("view.login.submit"));

        form.setForgotPassword(this.getTranslation("view.login.register"));

        loginForm.setI18n(i18n);

        loginForm.setAction("login");
        loginForm.addForgotPasswordListener(event -> this.navigateToRegisterPage());
        add(loginForm);
    }

    private void navigateToRegisterPage() {
        UI.getCurrent().navigate("register");
    }
}
