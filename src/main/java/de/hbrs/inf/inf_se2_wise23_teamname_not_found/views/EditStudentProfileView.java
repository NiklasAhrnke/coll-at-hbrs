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
import com.vaadin.flow.component.textfield.NumberField;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.component.upload.Upload;
import com.vaadin.flow.component.upload.receivers.MultiFileMemoryBuffer;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.router.Route;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.ProfileControl;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.StudentDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.User;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.Roles;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.SessionKeyStrings;

import javax.annotation.security.RolesAllowed;
import javax.validation.constraints.Email;

@Route("EditStudentProfile")
@RolesAllowed({Roles.STUDENT})
public class EditStudentProfileView extends Composite<VerticalLayout> {

    //private final Binder<StudentDTO> studentDTOBinder = new Binder<>(StudentDTO.class);

    public EditStudentProfileView(ProfileControl profileControl) {

        H2 title = new H2();
        title.setText(this.getTranslation("view.editStudentProfile.title"));

        TextField firstname = new TextField();
        firstname.setLabel(this.getTranslation("view.editStudentProfile.firstname.label"));
        firstname.setRequired(true);

        TextField lastname = new TextField();
        lastname.setLabel(this.getTranslation("view.editStudentProfile.lastname.label"));
        lastname.setRequired(true);

        TextField studyProgramme = new TextField();
        studyProgramme.setLabel(this.getTranslation("view.editStudentProfile.studyProgramme.label"));

        DatePicker dateOfBith = new DatePicker();
        dateOfBith.setLabel(this.getTranslation("view.editStudentProfile.dateOfBirth.label"));

        TextField matriculationNumber = new TextField();
        matriculationNumber.setLabel(this.getTranslation("view.editStudentProfile.matriculationNumber.label"));
        matriculationNumber.setRequired(true);

        EmailField email = new EmailField();
        email.setLabel(this.getTranslation("view.editStudentProfile.email.label"));
        email.setRequiredIndicatorVisible(true);

        TextField telephone = new TextField();
        telephone.setLabel(this.getTranslation("view.editStudentProfile.telephone.label"));

        MultiFileMemoryBuffer buffer = new MultiFileMemoryBuffer();
        Upload uploadProfilePicture = new Upload(buffer);
        uploadProfilePicture.addSucceededListener(event -> {
           //TODO
        });

        Button save = new Button();
        save.setText(this.getTranslation("view.editStudentProfile.save.text"));
        save.addThemeVariants(ButtonVariant.LUMO_PRIMARY);

        Label space1 = new Label("");
        space1.setHeight("1em");
        Label space2 = new Label("");
        space2.setHeight("1em");


        FormLayout formLayout = new FormLayout();
        formLayout.add(title, firstname, lastname, studyProgramme, dateOfBith, matriculationNumber, email, telephone, space1, uploadProfilePicture,space2, save);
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

        /*registration_number.setReadOnly(true);
        studentDTOBinder.bindInstanceFields(this);

        saveButton.addClickListener(e -> {
           StudentDTO studentData = studentDTOBinder.getBean();
           profileControl.updateProfile(studentData);

        });

        User currentUser = (User) UI.getCurrent().getSession().getAttribute(SessionKeyStrings.CURRENT_USER);
        studentDTOBinder.setBean(profileControl.getStudentByUser(currentUser));

        //add(first_name, last_name, registration_number, /*date_of_birth, degree_program, saveButton);
        */
    }


}
