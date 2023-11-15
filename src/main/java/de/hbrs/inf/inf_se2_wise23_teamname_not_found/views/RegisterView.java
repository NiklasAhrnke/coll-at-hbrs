package de.hbrs.inf.inf_se2_wise23_teamname_not_found.views;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.HtmlComponent;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.radiobutton.RadioButtonGroup;
import com.vaadin.flow.component.textfield.EmailField;
import com.vaadin.flow.component.textfield.PasswordField;
import com.vaadin.flow.router.HasDynamicTitle;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.server.auth.AnonymousAllowed;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.RegistrationError;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.RegistrationControl;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.EnumSet;
import java.util.Set;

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

        H2 title = new H2();
        title.setText(this.getTranslation("view.register.title"));

        RadioButtonGroup<String> accounttype = new RadioButtonGroup<>();
        accounttype.setLabel(this.getTranslation("view.register.accounttype.label"));
        accounttype.setItems(this.getTranslation("view.register.accounttype.student"), this.getTranslation("view.register.accounttype.company"));
        accounttype.setRequiredIndicatorVisible(true);

        EmailField username = new EmailField();
        username.setLabel(this.getTranslation("view.register.username.label"));
        username.setErrorMessage(this.getTranslation("view.register.username.errorMessage"));
        username.setClearButtonVisible(true);
        username.setRequiredIndicatorVisible(true);

        PasswordField password = new PasswordField();
        password.setLabel(this.getTranslation("view.register.password.label"));
        password.setRequired(true);
        //password.setPattern(this.getTranslation("view.register.password.pattern.regexp"));
        //password.setHelperText(this.getTranslation("view.register.password.helperText"));
        password.setErrorMessage(this.getTranslation("view.register.password.errorMessage"));

        PasswordField confirmPassword = new PasswordField();
        confirmPassword.setLabel(this.getTranslation("view.register.confirmPassword.label"));
        confirmPassword.setRequired(true);
        confirmPassword.setErrorMessage(this.getTranslation("view.register.confirmPassword.errorMessage"));

        Button register = new Button();
        register.setText(this.getTranslation("view.register.register.text"));
        register.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        register.addClickListener(event -> {
                    Set<RegistrationError> errors = this.registrationControl.registerUser(username.getValue(), password.getValue(), confirmPassword.getValue(), this.getTranslation("view.register.password.pattern.regexp"));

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

        Label space = new Label("");
        space.setHeight("1em");

        FormLayout formLayout = new FormLayout();
        formLayout.add(title, accounttype, username, password, confirmPassword,space, register);
        formLayout.setColspan(title, 2);
        formLayout.setColspan(accounttype, 2);
        formLayout.setColspan(username, 2);
        formLayout.setColspan(register, 2);
        formLayout.setMaxWidth("700px");
        formLayout.getStyle().set("align-self", "center");

        VerticalLayout layout = getContent();
        layout.add(formLayout);
        layout.setSizeFull();
        layout.setAlignItems(FlexComponent.Alignment.CENTER);
        layout.setJustifyContentMode(FlexComponent.JustifyContentMode.CENTER);



        /*this.setId("registrationView");

        Button cancel = new Button();
        cancel.setText("Cancel");
        cancel.addClickListener(event -> this.navigateToLogin());

        horizontalLayout.add(cancel, submit);

        FormLayout formLayout = new FormLayout();
        formLayout.add(username, password, confirmPassword, horizontalLayout); */
    }

    private void navigateToMain() {
        UI.getCurrent().navigate(MainView.class);
    }

    /*private void navigateToLogin() {
        UI.getCurrent().navigate(LoginView.class);
    }*/
}
