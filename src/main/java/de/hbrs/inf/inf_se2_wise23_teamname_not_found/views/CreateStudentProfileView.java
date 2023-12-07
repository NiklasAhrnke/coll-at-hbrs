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
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.component.upload.Upload;
import com.vaadin.flow.component.upload.receivers.MemoryBuffer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.BeforeEnterObserver;
import com.vaadin.flow.router.HasDynamicTitle;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.server.auth.AnonymousAllowed;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.RegistrationControl;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.ProvisionalUserDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.StudentDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.Roles;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.SessionKeyStrings;

import javax.annotation.security.RolesAllowed;

@Route("profile/create/student")
@RolesAllowed({Roles.CREATE_PROFILE})
@AnonymousAllowed
public class CreateStudentProfileView extends Composite<VerticalLayout> implements HasDynamicTitle, BeforeEnterObserver {

    private final RegistrationControl registrationControl;

    @Override
    public String getPageTitle() {
        return this.getTranslation("view.createStudentProfile.title");
    }

    private byte[] picture;

    public CreateStudentProfileView(RegistrationControl registrationControl) {
        this.registrationControl = registrationControl;

        H2 title = new H2();
        title.setText(this.getTranslation("view.createStudentProfile.title"));

        TextField firstname = new TextField();
        firstname.setLabel(this.getTranslation("view.createStudentProfile.firstname.label"));
        firstname.setRequired(true);
        firstname.setId("firstnameTextField");

        TextField lastname = new TextField();
        lastname.setLabel(this.getTranslation("view.createStudentProfile.lastname.label"));
        lastname.setRequired(true);
        lastname.setId("lastnameTextField");

        TextField studyProgramme = new TextField();
        studyProgramme.setLabel(this.getTranslation("view.createStudentProfile.studyProgramme.label"));
        studyProgramme.setId("studyProgrammeTextField");

        DatePicker dateOfBirth = new DatePicker();
        dateOfBirth.setLabel(this.getTranslation("view.createStudentProfile.dateOfBirth.label"));
        dateOfBirth.setId("dateOfBirthDatePicker");

        TextField matriculationNumber = new TextField();
        matriculationNumber.setLabel(this.getTranslation("view.createStudentProfile.matriculationNumber.label"));
        matriculationNumber.setRequired(true);
        matriculationNumber.setPattern("^[0-9]{7}$");
        matriculationNumber.setId("matriculationNumberTextField");

        TextArea description = new TextArea();
        description.setLabel(this.getTranslation("view.createStudentProfile.description.label"));
        description.setRequired(true);
        description.setId("descriptionTextArea");

        TextField zipcode = new TextField();
        zipcode.setLabel(this.getTranslation("view.createStudentProfile.zipcode.label"));
        zipcode.setRequired(true);
        zipcode.setId("zipcodeTextField");

        TextField city = new TextField();
        city.setLabel(this.getTranslation("view.createStudentProfile.city.label"));
        city.setRequired(true);
        city.setId("cityTextField");

        TextField street = new TextField();
        street.setLabel(this.getTranslation("view.createStudentProfile.street.label"));
        street.setRequired(true);
        street.setId("streetTextField");

        TextField houseNumber = new TextField();
        houseNumber.setLabel(this.getTranslation("view.createStudentProfile.houseNumber.label"));
        houseNumber.setRequired(true);
        houseNumber.setId("houseNumberTextField");

        EmailField email = new EmailField();
        email.setLabel(this.getTranslation("view.createStudentProfile.email.label"));
        email.setRequiredIndicatorVisible(true);
        email.setId("emailTextField");

        TextField telephone = new TextField();
        telephone.setLabel(this.getTranslation("view.createStudentProfile.telephone.label"));
        telephone.setId("telephoneTextField");

        MemoryBuffer buffer = new MemoryBuffer();
        Upload uploadProfilePicture = new Upload(buffer);
        uploadProfilePicture.setAcceptedFileTypes("image/jpeg", "image/png", "image/gif", "image/svg+xml");
        uploadProfilePicture.addSucceededListener(event -> {
            try {
                if(buffer.getInputStream() != null && buffer.getInputStream().available() > 0) {
                    this.picture = buffer.getInputStream().readAllBytes();
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });
        uploadProfilePicture.setId("uploadProfilePicture");

        Button save = new Button();
        save.setText(this.getTranslation("view.createStudentProfile.save.text"));
        save.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        save.addClickListener(event -> {
                    try {
                        StudentDTO studentDTO = this.registrationControl.registerStudent(
                                (ProvisionalUserDTO) UI.getCurrent().getSession().getAttribute("provisionalUserDTO"),
                                firstname.getValue(),
                                lastname.getValue(),
                                studyProgramme.getValue(),
                                dateOfBirth.getValue(),
                                Integer.parseInt(matriculationNumber.getValue()),
                                description.getValue(),
                                null,
                                false,
                                email.getValue(),
                                telephone.getValue(),
                                street.getValue(),
                                houseNumber.getValue(),
                                zipcode.getValue(),
                                city.getValue(),
                                "",
                                null
                        );
                        this.navigateToMain();
                    } catch (Exception e) {
                        this.navigateToLogin();
                    }
        });
        save.setId("saveButton");

        Button cancel = new Button();
        cancel.setText(this.getTranslation("view.createStudentProfile.cancel"));
        cancel.addClickListener(event -> this.navigateToLogin());
        cancel.setId("cancelButton");

        Label space1 = new Label("");
        space1.setHeight("1em");
        Label space2 = new Label("");
        space2.setHeight("1em");

        FormLayout formLayout = new FormLayout();
        formLayout.add(title, firstname, lastname, studyProgramme, dateOfBirth, matriculationNumber, description, zipcode, city, street, houseNumber, email, telephone, space1, uploadProfilePicture,space2, save, cancel);
        formLayout.setColspan(title, 4);
        formLayout.setColspan(firstname, 4);
        formLayout.setColspan(lastname, 4);
        formLayout.setColspan(studyProgramme, 4);
        formLayout.setColspan(dateOfBirth, 2);
        formLayout.setColspan(matriculationNumber, 2);
        formLayout.setColspan(description, 4);
        formLayout.setColspan(zipcode, 1);
        formLayout.setColspan(city, 3);
        formLayout.setColspan(street, 3);
        formLayout.setColspan(houseNumber, 1);
        formLayout.setColspan(email, 4);
        formLayout.setColspan(telephone, 4);
        formLayout.setColspan(uploadProfilePicture, 4);
        formLayout.setColspan(save, 4);
        formLayout.setColspan(cancel, 4);
        formLayout.setMaxWidth("700px");
        formLayout.getStyle().set("align-self", "center");
        formLayout.setResponsiveSteps(new FormLayout.ResponsiveStep("500px", 4));

        VerticalLayout layout = getContent();
        layout.add(formLayout);
        layout.setAlignItems(FlexComponent.Alignment.CENTER);
        layout.setJustifyContentMode(FlexComponent.JustifyContentMode.CENTER);
    }

    private void navigateToMain() {
        UI.getCurrent().navigate(MainView.class);
    }

    private void navigateToLogin() {
        UI.getCurrent().navigate(LoginView.class);
    }

    @Override
    public void beforeEnter(BeforeEnterEvent beforeEnterEvent) {
        String role =(String) UI.getCurrent().getSession().getAttribute(SessionKeyStrings.USER_ROLE);
        if(role != null){
            beforeEnterEvent.rerouteTo(MainView.class);
        }
    }
}
