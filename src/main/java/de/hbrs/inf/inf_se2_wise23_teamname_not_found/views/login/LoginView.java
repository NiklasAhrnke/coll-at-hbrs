package de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.login;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.Text;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.login.LoginForm;
import com.vaadin.flow.component.login.LoginI18n;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.BeforeEnterObserver;
import com.vaadin.flow.router.HasDynamicTitle;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.server.auth.AnonymousAllowed;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.LoginControl;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.exception.PasswordDoesNotMatchException;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.exception.UserDeprecatedException;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.exception.UserNotFoundException;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.SessionKeyStrings;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.company.CompanyMainView;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.student.MainView;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.registration.RegisterView;
import org.springframework.beans.factory.annotation.Value;

@Route("login")
@AnonymousAllowed
public class LoginView extends Composite<VerticalLayout> implements HasDynamicTitle, BeforeEnterObserver {

    private final LoginControl loginControl;

    @Override
    public String getPageTitle() {
        return this.getTranslation("view.login.title");
    }

    public LoginView(LoginControl loginControl, @Value("${inf_se2_wise23_teamname_not_found.source-revision}") String sourceRevision) {
        this.loginControl = loginControl;

        LoginI18n i18n = LoginI18n.createDefault();

        LoginI18n.Form form = i18n.getForm();
        form.setTitle(this.getTranslation("view.login.title"));
        form.setUsername(this.getTranslation("view.login.username"));
        form.setPassword(this.getTranslation("view.login.password"));
        form.setSubmit(this.getTranslation("view.login.submit"));
        form.setForgotPassword(this.getTranslation("view.login.register"));
        i18n.setForm(form);

        LoginI18n.ErrorMessage errorMessage = i18n.getErrorMessage();
        errorMessage.setTitle(this.getTranslation("view.login.username_or_password_false.title"));
        errorMessage.setMessage(this.getTranslation("view.login.username_or_password_false.message"));
        i18n.setErrorMessage(errorMessage);

        LoginForm loginForm = new LoginForm();
        loginForm.setI18n(i18n);
        loginForm.setId("loginForm"); // Added ID to the login form

        VerticalLayout layout = getContent();
        layout.add(loginForm);
        layout.setSizeFull();
        layout.setAlignItems(FlexComponent.Alignment.CENTER);
        layout.setJustifyContentMode(FlexComponent.JustifyContentMode.CENTER);

        if (!sourceRevision.startsWith("main")) {
            Text sourceRevisionLabel = new Text(sourceRevision);
            layout.add(sourceRevisionLabel);
        }

        loginForm.addLoginListener(event -> {
                    try {
                        if(this.loginControl.authenticate(event.getUsername(), event.getPassword())) {
                            this.navigateToMainPage();
                        }
                    } catch (UserNotFoundException userNotFoundException) {
                        i18n.getErrorMessage().setMessage(this.getTranslation("view.login.exception.text.userNotFound"));
                    } catch(PasswordDoesNotMatchException passwordDoesNotMatchException) {
                        i18n.getErrorMessage().setMessage(this.getTranslation("view.login.exception.text.passwordDoesNotMatch"));
                    } catch(UserDeprecatedException userDeprecatedException) {
                        i18n.getErrorMessage().setMessage(this.getTranslation("view.login.exception.text.userDeprecated"));
                    } catch(Exception e) {
                        i18n.getErrorMessage().setMessage(this.getTranslation("view.login.exception.text.default"));
                    } finally {
                        i18n.getErrorMessage().setTitle(this.getTranslation("view.login.exception.title"));
                        loginForm.setError(true);
                    }
                }
        );
        loginForm.addForgotPasswordListener(event -> navigateToRegisterPage());
    }

    private void navigateToMainPage() {
        if(UI.getCurrent().getSession().getAttribute(SessionKeyStrings.USER_ROLE).equals("STUDENT")) {
            UI.getCurrent().navigate(MainView.class);
        } else {
            UI.getCurrent().navigate(CompanyMainView.class);
        }
    }

    private void navigateToRegisterPage() {
        UI.getCurrent().navigate(RegisterView.class);
    }

    @Override
    public void beforeEnter(BeforeEnterEvent beforeEnterEvent) {
        String role =(String) UI.getCurrent().getSession().getAttribute(SessionKeyStrings.USER_ROLE);
        if(role != null){
            beforeEnterEvent.rerouteTo(MainView.class);
        }
    }
}