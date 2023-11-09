package de.hbrs.inf.inf_se2_wise23_teamname_not_found.views;

import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.login.LoginForm;
import com.vaadin.flow.component.login.LoginI18n;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.server.auth.AnonymousAllowed;

@PageTitle("")
@Route("login")
@AnonymousAllowed
public class LoginView extends VerticalLayout {

    public LoginView() {
        LoginForm loginForm = new LoginForm();
        LoginI18n i18n = LoginI18n.createDefault();
        LoginI18n.Form form = i18n.getForm();

        loginForm.getElement().getThemeList().add("dark");

        setJustifyContentMode(JustifyContentMode.CENTER);
        setAlignItems(Alignment.CENTER);

        form.setTitle(this.getTranslation("login.view.title"));

        form.setUsername(this.getTranslation("login.view.username"));
        form.setPassword(this.getTranslation("login.view.password"));

        form.setSubmit(this.getTranslation("login.view.submit"));

        form.setForgotPassword(this.getTranslation("login.view.register"));

        loginForm.setI18n(i18n);

        loginForm.setAction("login");
        loginForm.addForgotPasswordListener(event -> this.navigateToRegisterPage());
        add(loginForm);
    }

    private void navigateToRegisterPage() {
        UI.getCurrent().navigate("register");
    }
}
