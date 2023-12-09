package de.hbrs.inf.inf_se2_wise23_teamname_not_found.views;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.radiobutton.RadioButtonGroup;
import com.vaadin.flow.component.textfield.PasswordField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.HasDynamicTitle;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.server.auth.AnonymousAllowed;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.exception.*;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.ProvisionalUserDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.RegistrationControl;

@Route("register")
@AnonymousAllowed
public class RegisterView extends Composite<VerticalLayout> implements HasDynamicTitle {

    private final RegistrationControl registrationControl;

    @Override
    public String getPageTitle() {
        return this.getTranslation("view.register.title");
    }

    public RegisterView(RegistrationControl registrationControl) {
        this.registrationControl = registrationControl;

        H2 title = new H2();
        title.setText(this.getTranslation("view.register.title"));

        RadioButtonGroup<String> accountType = new RadioButtonGroup<>();
        accountType.setLabel(this.getTranslation("view.register.account-type.label"));
        accountType.setItems(this.getTranslation("view.register.account-type.student"), this.getTranslation("view.register.account-type.company"));
        accountType.setRequiredIndicatorVisible(true);
        accountType.setValue(this.getTranslation("view.register.account-type.student"));

        TextField username = new TextField();
        username.setLabel(this.getTranslation("view.register.username.label"));
        username.setMaxLength(128);
        username.setPattern(this.getTranslation("view.register.username.pattern.regexp"));
        username.setRequired(true);

        PasswordField password = new PasswordField();
        password.setLabel(this.getTranslation("view.register.password.label"));
        password.setPattern(this.getTranslation("view.register.password.pattern.regexp"));
        password.setMaxLength(512);
        password.setRequired(true);

        PasswordField confirmPassword = new PasswordField();
        confirmPassword.setLabel(this.getTranslation("view.register.confirmPassword.label"));
        confirmPassword.setRequired(true);

        Button register = new Button();
        register.setText(this.getTranslation("view.register.register.text"));
        register.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        register.addClickListener(event -> {
                    try {
                        ProvisionalUserDTO provisionalUserDTO = this.registrationControl.registerProvisionalUser(username.getValue(), password.getValue(), confirmPassword.getValue(), this.getTranslation("view.register.username.pattern.regexp"), this.getTranslation("view.register.password.pattern.regexp"));
                        UI.getCurrent().getSession().setAttribute("provisionalUserDTO", provisionalUserDTO);
                        if(accountType.getValue().equals(this.getTranslation("view.register.account-type.student"))) {
                            this.navigateToStudentProfile();
                        } else {
                            this.navigateToCreateCompanyProfile();
                        }
                    } catch(UsernameDoesNotMatchRegexException usernameDoesNotMatchRegexException) {
                        username.setErrorMessage(this.getTranslation("view.register.exception.text.usernameDoesNotMatchRegex"));
                        username.setInvalid(true);
                    } catch (UserAlreadyExistsException userAlreadyExistsException) {
                        username.setErrorMessage(this.getTranslation("view.register.exception.text.userAlreadyExists"));
                        username.setInvalid(true);
                    } catch(PasswordDoesNotMatchRegexException passwordDoesNotMatchRegexException) {
                        password.setErrorMessage(this.getTranslation("view.register.exception.text.passwordDoesNotMatchRegex"));
                        password.setInvalid(true);
                    } catch(PasswordDoesNotEqualConfirmException passwordDoesNotEqualConfirmException) {
                        confirmPassword.setErrorMessage(this.getTranslation("view.register.exception.text.passwordDoesNotEqualConfirm"));
                        confirmPassword.setInvalid(true);
                    } catch(Exception e) {
                        username.setErrorMessage(this.getTranslation("view.register.exception.text.default"));
                    }
        });

        Button cancel = new Button();
        cancel.setText(this.getTranslation("view.register.cancel"));
        cancel.addClickListener(event -> this.navigateToLogin());

        Label space = new Label("");
        space.setHeight("1em");

        FormLayout formLayout = new FormLayout();
        formLayout.add(title, accountType, username, password, confirmPassword,space, register, cancel);
        formLayout.setColspan(title, 2);
        formLayout.setColspan(accountType, 2);
        formLayout.setColspan(username, 2);
        formLayout.setColspan(register, 2);
        formLayout.setColspan(cancel, 2);
        formLayout.setMaxWidth("700px");
        formLayout.getStyle().set("align-self", "center");

        VerticalLayout layout = getContent();
        layout.add(formLayout);
        layout.setSizeFull();
        layout.setAlignItems(FlexComponent.Alignment.CENTER);
        layout.setJustifyContentMode(FlexComponent.JustifyContentMode.CENTER);
    }

    private void navigateToStudentProfile() {
        UI.getCurrent().navigate(CreateStudentProfileView.class);
    }

    private void navigateToCreateCompanyProfile() {
        UI.getCurrent().navigate(CreateCompanyProfileView.class);
    }

    private void navigateToLogin() {
        UI.getCurrent().navigate(LoginView.class);
    }
}
