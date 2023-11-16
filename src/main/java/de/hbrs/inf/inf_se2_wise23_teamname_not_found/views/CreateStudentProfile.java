package de.hbrs.inf.inf_se2_wise23_teamname_not_found.views;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.EmailField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.component.upload.Upload;
import com.vaadin.flow.component.upload.receivers.MemoryBuffer;
import com.vaadin.flow.router.HasDynamicTitle;
import com.vaadin.flow.router.Route;

import com.vaadin.flow.server.auth.AnonymousAllowed;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.ProfileCreationError;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.Roles;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.ProfileControl;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.exception.ProfileAlreadyExists;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.User;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.SessionKeyStrings;

import javax.annotation.security.RolesAllowed;
import java.util.Set;

@Route("profile/create/student")
@RolesAllowed({Roles.CREATE_PROFILE})
@AnonymousAllowed
public class CreateStudentProfile extends Composite<VerticalLayout> implements HasDynamicTitle {

    @Override
    public String getPageTitle() {
        return this.getTranslation("view.createStudentProfile.title");
    }

    private byte[] picture;

    public CreateStudentProfile(ProfileControl profileControl) {
        H2 title = new H2();
        title.setText(this.getTranslation("view.createStudentProfile.title"));

        TextField firstname = new TextField();
        firstname.setLabel(this.getTranslation("view.createStudentProfile.firstname.label"));
        firstname.setRequired(true);

        TextField lastname = new TextField();
        lastname.setLabel(this.getTranslation("view.createStudentProfile.lastname.label"));
        lastname.setRequired(true);

        TextField studyProgramme = new TextField();
        studyProgramme.setLabel(this.getTranslation("view.createStudentProfile.studyProgramme.label"));

        DatePicker dateOfBirth = new DatePicker();
        dateOfBirth.setLabel(this.getTranslation("view.createStudentProfile.dateOfBirth.label"));

        TextField matriculationNumber = new TextField();
        matriculationNumber.setLabel(this.getTranslation("view.createStudentProfile.matriculationNumber.label"));
        matriculationNumber.setRequired(true);
        matriculationNumber.setPattern("^[0-9]{7}$");

        EmailField email = new EmailField();
        email.setLabel(this.getTranslation("view.createStudentProfile.email.label"));
        email.setRequiredIndicatorVisible(true);

        TextField telephone = new TextField();
        telephone.setLabel(this.getTranslation("view.createStudentProfile.telephone.label"));

        MemoryBuffer buffer = new MemoryBuffer();
        Upload uploadProfilePicture = new Upload(buffer);
        uploadProfilePicture.setAcceptedFileTypes("image/jpeg", "image/png", "image/gif", "image/svg+xml");
        uploadProfilePicture.addSucceededListener(event -> {
            try {
                if(buffer != null && buffer.getInputStream() != null && buffer.getInputStream().available() > 0) {
                    this.picture = buffer.getInputStream().readAllBytes();
                }

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        Button save = new Button();
        save.setText(this.getTranslation("view.createStudentProfile.save.text"));
        save.addThemeVariants(ButtonVariant.LUMO_PRIMARY);

        Label space1 = new Label("");
        space1.setHeight("1em");
        Label space2 = new Label("");
        space2.setHeight("1em");

        FormLayout formLayout = new FormLayout();
        formLayout.add(title, firstname, lastname, studyProgramme, dateOfBirth, matriculationNumber, email, telephone, space1, uploadProfilePicture,space2, save);
        formLayout.setColspan(title, 2);
        formLayout.setColspan(studyProgramme, 2);
        formLayout.setColspan(matriculationNumber, 2);
        formLayout.setColspan(email, 2);
        formLayout.setColspan(telephone, 2);
        formLayout.setColspan(uploadProfilePicture, 2);
        formLayout.setColspan(save, 2);
        formLayout.setMaxWidth("700px");
        formLayout.getStyle().set("align-self", "center");

        VerticalLayout layout = getContent();
        layout.add(formLayout);
        layout.setSizeFull();
        layout.setAlignItems(FlexComponent.Alignment.CENTER);
        layout.setJustifyContentMode(FlexComponent.JustifyContentMode.CENTER);

        save.addClickListener(event -> {

            try {
                Set<ProfileCreationError> result = profileControl.createStudentProfile(this.getCurrentUser(), firstname.getValue(), lastname.getValue(), studyProgramme.getValue(),
                        dateOfBirth.getValue(), matriculationNumber.getValue(), picture, new byte[]{0});

                for (ProfileCreationError error : result) {

                    switch (error) {

                        case FIRSTNAME_NOT_REGEX -> {
                            firstname.setErrorMessage("Not Firstname Regex");
                            firstname.setInvalid(true);
                        }

                        case LASTNAME_NOT_REGEX -> {
                            lastname.setErrorMessage("Not Lastname Regex");
                            lastname.setInvalid(true);
                        }
                        case DATE_IS_NULL -> {
                            dateOfBirth.setErrorMessage("Date is null");
                            dateOfBirth.setInvalid(true);
                        }

                        case MATRICELNUMBER_NOT_REGEX -> {
                            matriculationNumber.setErrorMessage("Not Matrikelnummer Regex");
                            matriculationNumber.setInvalid(true);
                        }
                    }
                }

                if(result.isEmpty()) {
                    this.navigateToMain();
                }

            } catch (ProfileAlreadyExists ex) {
                this.navigateToLogin();
            }
        });

        this.getContent().add(formLayout);
    }

    private User getCurrentUser() {
        return (User) UI.getCurrent().getSession().getAttribute(SessionKeyStrings.CURRENT_USER);
    }

    private void navigateToMain() {
        UI.getCurrent().navigate(MainView.class);
    }

    private void navigateToCreateProfile() {
        UI.getCurrent().navigate(ChooseProfile.class);
    }
    private void navigateToLogin() {
        UI.getCurrent().navigate(LoginView.class);
    }
}
