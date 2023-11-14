package de.hbrs.inf.inf_se2_wise23_teamname_not_found.views;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.EmailField;
import com.vaadin.flow.component.textfield.PasswordField;
import com.vaadin.flow.router.HasDynamicTitle;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.server.auth.AnonymousAllowed;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.Utils.RegistrationError;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.RegistrationControl;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.EnumSet;

@Route("register")
@AnonymousAllowed
public class RegisterView extends Composite<VerticalLayout> implements HasDynamicTitle {

    @Autowired
    private RegistrationControl registrationControl;

    @Override
    public String getPageTitle() {
        return this.getTranslation("view.register.title");
    }

    public RegisterView() {
        this.setId("registrationView");

        EmailField username = new EmailField(this.getTranslation("view.register.username.label"));
        username.setErrorMessage(this.getTranslation("view.register.username.errorMessage"));
        username.setClearButtonVisible(true);
        username.setRequiredIndicatorVisible(true);

        PasswordField password = new PasswordField();
        password.setRequired(true);
        password.setLabel(this.getTranslation("view.register.password.label"));
        password.setPattern(this.getTranslation("view.register.password.pattern.regexp"));
        password.setHelperText(this.getTranslation("view.register.password.helperText"));
        password.setErrorMessage(this.getTranslation("view.register.password.errorMessage"));

        PasswordField confirmPassword = new PasswordField();
        confirmPassword.setRequired(true);
        confirmPassword.setLabel(this.getTranslation("view.register.confirmPassword.label"));
        password.setHelperText(this.getTranslation("view.register.password.helperText"));
        password.setErrorMessage(this.getTranslation("view.register.confirmPassword.errorMessage"));

        HorizontalLayout horizontalLayout = new HorizontalLayout();

        Button cancel = new Button();
        cancel.setText("Cancel");
        cancel.addClickListener(event -> this.navigateToLogin());

        Button submit = new Button();
        submit.setText("Register");
        submit.addClickListener(event -> {
            EnumSet<RegistrationError> errors = this.registrationControl.registerUser(username.getValue(), password.getValue(), confirmPassword.getValue(), this.getTranslation("view.register.password.pattern.regexp"));

            for (RegistrationError error : errors) {

                switch (error) {

                    case NAME_ALREADY_EXISTS ->
                        {
                            username.setErrorMessage(this.getTranslation("view.register.username.userAlreadyExists"));
                            username.setInvalid(true);
                        }

                    case PASSWORD_DOES_NOT_MATCH_REGEX ->
                        {
                            password.setErrorMessage(this.getTranslation("view.register.password.errorMessage"));
                            password.setInvalid(true);
                        }

                    case PASSWORD_DOES_NOT_MATCH ->
                        {
                            confirmPassword.setErrorMessage(this.getTranslation("view.register.confirmPassword.passwordDoesNotMatch"));
                            confirmPassword.setInvalid(true);
                        }
                }
            }

            if (errors.isEmpty()) {
                this.navigateToMain();
            }
        }
        );

        horizontalLayout.add(cancel, submit);

        FormLayout formLayout = new FormLayout();
        formLayout.add(username, password, confirmPassword, horizontalLayout);
        this.getContent().add(formLayout);
    }

    private void navigateToMain() {
        UI.getCurrent().navigate(ChooseProfile.class);
    }

    private void navigateToLogin() {
        UI.getCurrent().navigate(LoginView.class);
    }
}
