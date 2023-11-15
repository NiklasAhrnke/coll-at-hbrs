package de.hbrs.inf.inf_se2_wise23_teamname_not_found.views;

import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.NumberField;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.router.Route;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.ProfileControl;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.StudentDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.User;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.Roles;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.SessionKeyStrings;

import javax.annotation.security.RolesAllowed;

@Route("EditStudentProfile")
@RolesAllowed({Roles.STUDENT})
public class EditStudentProfileView extends VerticalLayout {
    //DatePicker date_of_birth = new DatePicker("Date of birth");
    TextField degree_program = new TextField("Degree Program");

    TextField first_name = new TextField("First Name");
    TextField last_name = new TextField("Last Name");
    TextField registration_number = new TextField("Registration Number");
    Button saveButton = new Button("Save");
    private final Binder<StudentDTO> studentDTOBinder = new Binder<>(StudentDTO.class);

    public EditStudentProfileView(ProfileControl profileControl) {
        registration_number.setReadOnly(true);
        studentDTOBinder.bindInstanceFields(this);

        saveButton.addClickListener(e -> {
           StudentDTO studentData = studentDTOBinder.getBean();
           profileControl.updateProfile(studentData);

        });

        User currentUser = (User) UI.getCurrent().getSession().getAttribute(SessionKeyStrings.CURRENT_USER);
        studentDTOBinder.setBean(profileControl.getStudentByUser(currentUser));

        add(first_name, last_name, registration_number, /*date_of_birth,*/ degree_program, saveButton);
    }


}
