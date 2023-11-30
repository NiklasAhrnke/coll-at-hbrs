package de.hbrs.inf.inf_se2_wise23_teamname_not_found.views;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;

import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;

import com.vaadin.flow.router.Route;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.AdvertisementControl;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.AdvertisementDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.ApplicationDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.CompanyDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.StudentDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.AdvertisementCategory;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.EmploymentType;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.User;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.AdvertisementCategoryRepository;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.Roles;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.SessionKeyStrings;


import javax.annotation.security.RolesAllowed;
import java.util.LinkedList;


@Route("CreateAdvertisement")
@RolesAllowed({Roles.COMPANY})
public class CreateAdvertisementView extends Composite<VerticalLayout> {

    TextField benefits = new TextField("Benefits");
    TextField title = new TextField("Job Title");
    TextField max_salary = new TextField("Maximum Salary");
    TextField min_salary = new TextField("Minimum Salary");
    TextField qualifications = new TextField("Qualifications");
    DatePicker start_off_date = new DatePicker("Starting Date");
    TextField work_description = new TextField("Work Description");
    TextField work_hours = new TextField("Work Hours");
    ComboBox<String> advertisement_category_name= new ComboBox<>("Category");
    ComboBox<String> employment_type_name = new ComboBox<>("Job Type");


    private final Binder<AdvertisementDTO> applicationDTOBinder = new Binder<>(AdvertisementDTO.class);

    private AdvertisementCategoryRepository advertisementCategoryRepository;
    public CreateAdvertisementView(AdvertisementControl advertisementControl) {


        benefits.setRequired(true);
        title.setRequired(true);
        min_salary.setRequired(true);
        max_salary.setRequired(true);
        qualifications.setRequired(true);
        qualifications.setRequired(true);
        start_off_date.setRequired(true);
        start_off_date.setRequired(true);
        work_description.setRequired(true);
        work_hours.setRequired(true);
        advertisement_category_name.setRequired(true);
        employment_type_name.setRequired(true);
        advertisement_category_name.setItems(advertisementControl.getNameList());
        employment_type_name.setItems(advertisementControl.getEmployment());

        //advertisement_category_id.setItemLabelGenerator();

        Button save = new Button("Save");

        User currentUser = (User) UI.getCurrent().getSession().getAttribute(SessionKeyStrings.CURRENT_USER);

        save.addClickListener(e -> {
            AdvertisementDTO applicationData = applicationDTOBinder.getBean();
            advertisementControl.createAdvertisement(applicationData, currentUser);

        });




        VerticalLayout layout = getContent();
        layout.add(title,work_description,employment_type_name,advertisement_category_name,qualifications,benefits,min_salary,max_salary,work_hours,start_off_date);

    }
}
