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
import com.vaadin.flow.component.radiobutton.RadioButtonGroup;
import com.vaadin.flow.component.textfield.TextArea;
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

@Route(value = "CreateAdvertisement", layout = MainLayout.class)
@RolesAllowed({Roles.COMPANY})
public class CreateAdvertisementView extends Composite<VerticalLayout> implements HasDynamicTitle {
    private final Binder<AdvertisementDTO> applicationDTOBinder = new Binder<>(AdvertisementDTO.class);

    @Override
    public String getPageTitle() {
        return this.getTranslation("view.CreateAdvertisementView.title");
    }

    public CreateAdvertisementView(AdvertisementControl advertisementControl) {

        H2 title = new H2();
        title.setText(this.getTranslation("view.CreateAdvertisementView.title"));

        RadioButtonGroup<String> advertisementType = new RadioButtonGroup<>();
        advertisementType.setLabel(this.getTranslation("view.CreateAdvertisementView.advertisementType.label"));
        advertisementType.setItems(this.getTranslation("view.CreateAdvertisementView.advertisementType.careerStarter"), this.getTranslation("view.CreateAdvertisementView.advertisementType.internship"), this.getTranslation("view.CreateAdvertisementView.advertisementType.thesis"));
        advertisementType.setRequiredIndicatorVisible(true);

        TextField jobTitle = new TextField(this.getTranslation("view.CreateAdvertisementView.job-title.label"));
        jobTitle.setRequired(true);

        TextField work_hours = new TextField(this.getTranslation("view.CreateAdvertisementView.work-hours.label"));
        work_hours.setRequired(true);

        TextField salary = new TextField(this.getTranslation("view.CreateAdvertisementView.salary.label"));
        salary.setRequired(true);

        DatePicker start_off_date = new DatePicker(this.getTranslation("view.CreateAdvertisementView.start-off-date.label"));
        start_off_date.setRequired(true);

        TextField timeLimit = new TextField(this.getTranslation("view.CreateAdvertisementView.timeLimit.label"));
        timeLimit.setRequired(true);

        TextArea qualifications = new TextArea(this.getTranslation("view.CreateAdvertisementView.qualifications"));
        qualifications.setRequired(true);

        TextArea work_description = new TextArea(this.getTranslation("view.CreateAdvertisementView.work-description"));
        work_description.setRequired(true);

        Label space = new Label("");
        space.setHeight("1em");

        setIds();
        //advertisement_category_id.setItemLabelGenerator();

        Button createAdvertisementButton = new Button(this.getTranslation("view.CreateAdvertisementView.button.text"));
        createAdvertisementButton.addThemeVariants(ButtonVariant.LUMO_PRIMARY);

        User currentUser = (User) UI.getCurrent().getSession().getAttribute(SessionKeyStrings.CURRENT_USER);

        createAdvertisementButton.addClickListener(e -> {
            AdvertisementDTO applicationData = applicationDTOBinder.getBean();
            advertisementControl.createAdvertisement(applicationData, currentUser);
        });

        FormLayout formlayout = new FormLayout();
        formlayout.add(title, advertisementType, jobTitle, work_hours, salary, start_off_date, timeLimit, qualifications, work_description, space, createAdvertisementButton);
        formlayout.setColspan(title, 4);
        formlayout.setColspan(advertisementType, 4);
        formlayout.setColspan(jobTitle, 4);
        formlayout.setColspan(work_hours, 1);
        formlayout.setColspan(salary, 1);
        formlayout.setColspan(start_off_date, 1);
        formlayout.setColspan(timeLimit, 1);
        formlayout.setColspan(qualifications, 4);
        formlayout.setColspan(work_description, 4);
        formlayout.setColspan(createAdvertisementButton, 4);
        formlayout.setMaxWidth("700px");
        formlayout.getStyle().set("align-self", "center");
        formlayout.setResponsiveSteps(new FormLayout.ResponsiveStep("500px", 4));

        VerticalLayout layout = getContent();
        layout.add(formlayout);
        layout.setSizeFull();
        layout.setAlignItems(FlexComponent.Alignment.CENTER);
        layout.setJustifyContentMode(FlexComponent.JustifyContentMode.CENTER);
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
