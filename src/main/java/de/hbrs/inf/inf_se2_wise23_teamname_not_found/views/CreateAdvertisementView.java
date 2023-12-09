package de.hbrs.inf.inf_se2_wise23_teamname_not_found.views;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;

import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.router.HasDynamicTitle;
import com.vaadin.flow.router.Route;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.AdvertisementControl;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.AdvertisementDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.User;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.Roles;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.SessionKeyStrings;

import javax.annotation.security.RolesAllowed;

@Route("CreateAdvertisement")
@RolesAllowed({Roles.COMPANY})
public class CreateAdvertisementView extends Composite<VerticalLayout> implements HasDynamicTitle {

    TextField benefits = new TextField(this.getTranslation("view.CreateAdvertisementView.benefits"));
    TextField title = new TextField(this.getTranslation("view.CreateAdvertisementView.job-title"));
    TextField max_salary = new TextField(this.getTranslation("view.CreateAdvertisementView.max-salary"));
    TextField min_salary = new TextField(this.getTranslation("view.CreateAdvertisementView.min-salary"));
    TextField qualifications = new TextField(this.getTranslation("view.CreateAdvertisementView.qualifications"));
    DatePicker start_off_date = new DatePicker(this.getTranslation("view.CreateAdvertisementView.start-off-date"));
    TextField work_description = new TextField(this.getTranslation("view.CreateAdvertisementView.work-description"));
    TextField work_hours = new TextField(this.getTranslation("view.CreateAdvertisementView.work-hours"));
    ComboBox<String> advertisement_category_name= new ComboBox<>(this.getTranslation("view.CreateAdvertisementView.category"));
    ComboBox<String> employment_type_name = new ComboBox<>(this.getTranslation("view.CreateAdvertisementView.employment-type"));

    private final Binder<AdvertisementDTO> applicationDTOBinder = new Binder<>(AdvertisementDTO.class);

    @Override
    public String getPageTitle() {
        return this.getTranslation("view.CreateAdvertisementView.title");
    }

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

        setIds();
        //advertisement_category_id.setItemLabelGenerator();

        Button save = new Button(this.getTranslation("view.CreateAdvertisementView.form.save"));

        User currentUser = (User) UI.getCurrent().getSession().getAttribute(SessionKeyStrings.CURRENT_USER);

        save.addClickListener(e -> {
            AdvertisementDTO applicationData = applicationDTOBinder.getBean();
            advertisementControl.createAdvertisement(applicationData, currentUser);

        });

        VerticalLayout layout = getContent();
        layout.add(title,work_description,employment_type_name,advertisement_category_name,qualifications,benefits,min_salary,max_salary,work_hours,start_off_date);
    }

    private void setIds() {
        title.setId("title");
        work_description.setId("work_description");
        employment_type_name.setId("employment_type_name");
        advertisement_category_name.setId("advertisement_category_name");
        qualifications.setId("qualifications");
        benefits.setId("benefits");
        min_salary.setId("min_salary");
        max_salary.setId("max_salary");
        work_hours.setId("work_hours");
        start_off_date.setId("start_off_date");
    }
}
