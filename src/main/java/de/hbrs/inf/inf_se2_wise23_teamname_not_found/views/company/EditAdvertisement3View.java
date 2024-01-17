package de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.company;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.Text;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.renderer.ComponentRenderer;
import com.vaadin.flow.router.HasDynamicTitle;
import com.vaadin.flow.router.Route;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.AdvertisementControl;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.AdvertisementDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.CompanyDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.factories.AdvertisementFactory;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.Roles;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.SessionKeyStrings;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.company.CompanyMainView;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.components.MainLayout;

import javax.annotation.security.RolesAllowed;
import java.time.LocalDateTime;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.Text;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.renderer.ComponentRenderer;
import com.vaadin.flow.router.HasDynamicTitle;
import com.vaadin.flow.router.Route;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.AdvertisementControl;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.AdvertisementDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.CompanyDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.factories.AdvertisementFactory;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.Roles;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.SessionKeyStrings;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.company.CompanyMainView;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.components.MainLayout;
import javax.annotation.security.RolesAllowed;
import java.time.LocalDateTime;

@Route(value = "EditAdvertisement2", layout = MainLayout.class)
@RolesAllowed({Roles.COMPANY})

public class EditAdvertisement3View   extends Composite<VerticalLayout> implements HasDynamicTitle{


    private final Binder<AdvertisementDTO> applicationDTOBinder = new Binder<>(AdvertisementDTO.class);

    @Override
    public String getPageTitle() {
      return this.getTranslation("view.EditAdvertisement2View.title");
    }

    public EditAdvertisement3View(AdvertisementControl advertisementControl) {
      H2 title = new H2();
      title.setText(this.getTranslation("view.EditAdvertisement2View.title"));

      ComboBox<String> advertisementType = new ComboBox<>();
      advertisementType.setLabel(this.getTranslation("view.CreateAdvertisementView.advertisementType.label"));
      advertisementType.setRequiredIndicatorVisible(true);
      advertisementType.setId("advertisementTypeComboBox");

      TextField min_salary = new TextField(this.getTranslation("view.CreateAdvertisementView.min_salary.label"));
      min_salary.setRequired(true);
      min_salary.setId("minSalaryTextField");

      TextField max_salary = new TextField(this.getTranslation("view.CreateAdvertisementView.max_salary.label"));
      max_salary.setRequired(true);
      max_salary.setId("maxSalaryTextField");
      String[] categories = {this.getTranslation("view.CreateAdvertisementView.advertisementType.internship"),
              this.getTranslation("view.CreateAdvertisementView.advertisementType.careerStarter"),
              this.getTranslation("view.CreateAdvertisementView.advertisementType.thesis")

      };
      advertisementType.setItems(categories);
      advertisementType.setRenderer(new ComponentRenderer<>(item -> new HorizontalLayout(new Text(item))));

      TextField jobTitle = new TextField(this.getTranslation("view.CreateAdvertisementView.job-title.label"));
      jobTitle.setRequired(true);
      jobTitle.setId("jobTitleTextField");

      ComboBox<String> employmentType = new ComboBox<>();
      employmentType.setLabel(this.getTranslation("view.CreateAdvertisementView.employmentType.label"));
      employmentType.setRequired(true);
      employmentType.setId("employmentTypeComboBox");
      String[] employment_types = {this.getTranslation("view.CreateAdvertisementView.employmentType.full-time"),
              this.getTranslation("view.CreateAdvertisementView.employmentType.part-time"),
              this.getTranslation("view.CreateAdvertisementView.employmentType.mini-job")};
      employmentType.setItems((employment_types));
      employmentType.setRenderer(new ComponentRenderer<>(item -> new HorizontalLayout(new Text(item))));

      TextField work_hours = new TextField(this.getTranslation("view.CreateAdvertisementView.work-hours.label"));
      work_hours.setRequired(true);
      work_hours.setId("workHoursTextField");

      DatePicker start_off_date = new DatePicker(this.getTranslation("view.CreateAdvertisementView.start-off-date.label"));
      start_off_date.setRequired(true);
      start_off_date.setId("startOffDatePicker");

      TextArea qualifications = new TextArea(this.getTranslation("view.CreateAdvertisementView.qualifications"));
      qualifications.setRequired(true);
      qualifications.setId("qualificationsTextArea");

      TextArea work_description = new TextArea(this.getTranslation("view.CreateAdvertisementView.work-description"));
      work_description.setRequired(true);
      work_description.setId("workDescriptionTextArea");

      TextArea benefits = new TextArea(this.getTranslation("view.CreateAdvertisementView.benefits.label"));
      benefits.setRequired(true);
      benefits.setId("benefitsTextArea");

      Label space = new Label("");
      space.setHeight("1em");

      //advertisement_category_id.setItemLabelGenerator();

      Button createAdvertisementButton = new Button(this.getTranslation("view.EditAdvertisement2View.button.text"));
      createAdvertisementButton.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
      createAdvertisementButton.setId("createAdvertisementButton");

      createAdvertisementButton.addClickListener(e -> {
        CompanyDTO currentUser = (CompanyDTO) UI.getCurrent().getSession().getAttribute(SessionKeyStrings.CURRENT_USER);
        advertisementControl.createAdvertisement(currentUser, null, AdvertisementFactory.getIndex(categories, advertisementType), jobTitle.getValue(), LocalDateTime.now(), start_off_date.getValue(), qualifications.getValue(),
                work_description.getValue(), benefits.getValue(), work_hours.getValue(), Double.parseDouble(min_salary.getValue()), Double.parseDouble(max_salary.getValue()), AdvertisementFactory.getIndex(employment_types, employmentType));
        UI.getCurrent().navigate(CompanyMainView.class);
      });

      FormLayout formlayout = new FormLayout();
      formlayout.add(title, advertisementType, min_salary, max_salary, jobTitle, employmentType, work_hours, start_off_date, qualifications, work_description, benefits, space, createAdvertisementButton);
      formlayout.setColspan(title, 3);
      formlayout.setColspan(advertisementType, 1);
      formlayout.setColspan(min_salary, 1);
      formlayout.setColspan(max_salary, 1);
      formlayout.setColspan(jobTitle, 3);
      formlayout.setColspan(employmentType, 1);
      formlayout.setColspan(work_hours, 1);
      formlayout.setColspan(start_off_date, 1);
      formlayout.setColspan(qualifications, 3);
      formlayout.setColspan(work_description, 3);
      formlayout.setColspan(benefits, 3);
      formlayout.setColspan(createAdvertisementButton, 3);
      formlayout.setMaxWidth("700px");
      formlayout.getStyle().set("align-self", "center");
      formlayout.setResponsiveSteps(new FormLayout.ResponsiveStep("500px", 3));

      VerticalLayout layout = getContent();
      layout.add(formlayout);
      layout.setSizeFull();
      layout.setAlignItems(FlexComponent.Alignment.CENTER);
      layout.setJustifyContentMode(FlexComponent.JustifyContentMode.CENTER);
    }
  }

