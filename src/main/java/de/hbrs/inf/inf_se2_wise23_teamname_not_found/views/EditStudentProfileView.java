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
import com.vaadin.flow.component.upload.receivers.MultiFileMemoryBuffer;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.router.HasDynamicTitle;
import com.vaadin.flow.router.Route;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.ProfileControl;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.StudentDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.Roles;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.SessionKeyStrings;

import javax.annotation.security.RolesAllowed;

// TODO: Deprecated (Needs to be deleted)
@Route("EditStudentProfile")
@RolesAllowed({Roles.STUDENT})
public class EditStudentProfileView extends Composite<VerticalLayout> implements HasDynamicTitle {

    private final Binder<StudentDTO> studentDTOBinder = new Binder<>(StudentDTO.class);

    TextField first_name = new TextField();
    TextField last_name = new TextField();
    TextField degree_program = new TextField();
    DatePicker dob = new DatePicker();
    TextField registration_number = new TextField();
    EmailField email = new EmailField();
    TextField phone_number = new TextField();
    MultiFileMemoryBuffer buffer = new MultiFileMemoryBuffer();
    Upload uploadProfilePicture = new Upload(buffer);

    @Override
    public String getPageTitle() {
        return this.getTranslation("view.editStudentProfile.title");
    }

    public EditStudentProfileView(ProfileControl profileControl) {
        H2 title = new H2();
        title.setText(this.getTranslation("view.editStudentProfile.title"));

        first_name.setLabel(this.getTranslation("view.editStudentProfile.firstname.label"));
        first_name.setRequired(true);
        first_name.setId("firstNameTextField");

        last_name.setLabel(this.getTranslation("view.editStudentProfile.lastname.label"));
        last_name.setRequired(true);
        last_name.setId("lastNameTextField");

        degree_program.setLabel(this.getTranslation("view.editStudentProfile.studyProgramme.label"));
        degree_program.setId("degreeProgramTextField");

        dob.setLabel(this.getTranslation("view.editStudentProfile.dateOfBirth.label"));
        dob.setId("dobDatePicker");

        registration_number.setLabel(this.getTranslation("view.editStudentProfile.matriculationNumber.label"));
        registration_number.setRequired(true);
        registration_number.setId("registrationNumberTextField");

        email.setLabel(this.getTranslation("view.editStudentProfile.email.label"));
        email.setRequiredIndicatorVisible(true);
        email.setId("emailTextField");

        phone_number.setLabel(this.getTranslation("view.editStudentProfile.telephone.label"));
        phone_number.setId("phoneNumberTextField");

        uploadProfilePicture.addSucceededListener(event -> {
           //TODO
        });
        uploadProfilePicture.setId("uploadProfilePictureUpload");

        Button save = new Button();
        save.setText(this.getTranslation("view.editStudentProfile.save.text"));
        save.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        save.setId("saveButton");

        Label space1 = new Label("");
        space1.setHeight("1em");
        Label space2 = new Label("");
        space2.setHeight("1em");

        FormLayout formLayout = new FormLayout();
        formLayout.add(title, first_name, last_name, degree_program, dob, registration_number, email, phone_number, space1, uploadProfilePicture,space2, save);
        formLayout.setColspan(title, 2);
        formLayout.setColspan(degree_program, 2);
        formLayout.setColspan(registration_number, 2);
        formLayout.setColspan(email, 2);
        formLayout.setColspan(phone_number, 2);
        formLayout.setColspan(uploadProfilePicture, 2);
        formLayout.setColspan(save, 2);
        formLayout.setMaxWidth("700px");
        formLayout.getStyle().set("align-self", "center");

        VerticalLayout layout = getContent();
        layout.add(formLayout);
        layout.setSizeFull();
        layout.setAlignItems(FlexComponent.Alignment.CENTER);
        layout.setJustifyContentMode(FlexComponent.JustifyContentMode.CENTER);

        registration_number.setReadOnly(true);
        studentDTOBinder.bindInstanceFields(this);
        studentDTOBinder.bind(dob,StudentDTO::getDateOfBirth, StudentDTO::setDateOfBirth);
        studentDTOBinder.bind(email, StudentDTO::getEmail, StudentDTO::setEmail);
        studentDTOBinder.bind(phone_number, StudentDTO::getPhone_number, StudentDTO::setPhone_number);

        save.addClickListener(e -> {
           StudentDTO studentData = studentDTOBinder.getBean();
           profileControl.updateProfile(studentData);

        });
        StudentDTO currentUser =  (StudentDTO) UI.getCurrent().getSession().getAttribute(SessionKeyStrings.CURRENT_USER);
        System.out.println(currentUser);
        studentDTOBinder.setBean(currentUser);
        System.out.println("BEAN " + studentDTOBinder.getBean());
    }
}