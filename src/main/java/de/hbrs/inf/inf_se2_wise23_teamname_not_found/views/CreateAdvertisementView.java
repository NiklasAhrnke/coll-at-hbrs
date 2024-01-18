package de.hbrs.inf.inf_se2_wise23_teamname_not_found.views;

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
import com.vaadin.flow.data.value.ValueChangeMode;
import com.vaadin.flow.router.HasDynamicTitle;
import com.vaadin.flow.router.Route;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.AdvertisementControl;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.exception.*;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.AdvertisementDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.CompanyDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.factories.AdvertisementFactory;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.PatternMatching;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.Roles;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.SessionKeyStrings;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.company.CompanyMainView;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.components.MainLayout;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.components.NotificationComponent;

import javax.annotation.security.RolesAllowed;

import java.time.LocalDate;
import java.time.LocalDateTime;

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

        ComboBox<String> advertisementType = new ComboBox<>();
        advertisementType.setLabel(this.getTranslation("view.CreateAdvertisementView.advertisementType.label"));
        advertisementType.setRequiredIndicatorVisible(true);
        advertisementType.setId("advertisementTypeComboBox");

        TextField min_salary = new TextField(this.getTranslation("view.CreateAdvertisementView.min_salary.label"));
        min_salary.setRequired(false);
        min_salary.setId("minSalaryTextField");
        min_salary.setValueChangeMode(ValueChangeMode.EAGER);
        min_salary.addValueChangeListener(valueChangeEvent -> {
            if(!PatternMatching.checkPattern("\\d*", valueChangeEvent.getValue())) {
                min_salary.setErrorMessage("Bitte geben Sie ein gültiges minimales Gehalt an");
                min_salary.setInvalid(true);
            } else {
                min_salary.setInvalid(false);
            }
        });

        TextField max_salary = new TextField(this.getTranslation("view.CreateAdvertisementView.max_salary.label"));
        max_salary.setRequired(false);
        max_salary.setId("maxSalaryTextField");
        String[] categories = {this.getTranslation("view.CreateAdvertisementView.advertisementType.internship"),
                               this.getTranslation("view.CreateAdvertisementView.advertisementType.careerStarter"),
                this.getTranslation("view.CreateAdvertisementView.advertisementType.thesis")

        };
        max_salary.setValueChangeMode(ValueChangeMode.EAGER);
        max_salary.addValueChangeListener(valueChangeEvent -> {
            if(!PatternMatching.checkPattern("\\d*", valueChangeEvent.getValue())) {
                max_salary.setErrorMessage("Bitte geben Sie ein gültiges maximales Gehalt an");
                max_salary.setInvalid(true);
            } else {
                max_salary.setInvalid(false);
            }
        });
        advertisementType.setItems(categories);
        advertisementType.setRenderer(new ComponentRenderer<>(item -> new HorizontalLayout(new Text(item))));

        TextField jobTitle = new TextField(this.getTranslation("view.CreateAdvertisementView.job-title.label"));
        jobTitle.setRequired(true);
        jobTitle.setId("jobTitleTextField");
        jobTitle.setValueChangeMode(ValueChangeMode.EAGER);
        jobTitle.addValueChangeListener(event -> {
            if(!PatternMatching.checkPattern("[a-zA-Z\\d\\s]{1,256}", event.getValue())) {
                jobTitle.setErrorMessage("Bitte geben Sie ein gültigen Titel an");
                jobTitle.setInvalid(true);
            } else {
                jobTitle.setInvalid(false);
            }
        });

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
        work_hours.setValueChangeMode(ValueChangeMode.EAGER);
        work_hours.addValueChangeListener(event -> {
            if(!PatternMatching.checkPattern("[a-zA-Z\\d\\s]{1,256}", event.getValue())) {
                work_hours.setErrorMessage("Bitte geben Sie gültige Arbeitszeiten an");
                work_hours.setInvalid(true);
            } else {
                work_hours.setInvalid(false);
            }
        });

        DatePicker start_off_date = new DatePicker(this.getTranslation("view.CreateAdvertisementView.start-off-date.label"));
        start_off_date.setRequired(true);
        start_off_date.setId("startOffDatePicker");
        start_off_date.addValueChangeListener(event -> {
            if(start_off_date.getValue().isBefore(LocalDate.now()) || start_off_date.getValue() == null) {
                start_off_date.setErrorMessage("Bitte geben Sie gültige Einstiegsdatum an");
                start_off_date.setInvalid(true);
            } else {
                start_off_date.setInvalid(false);
            }
        });

        TextArea qualifications = new TextArea(this.getTranslation("view.CreateAdvertisementView.qualifications"));
        qualifications.setRequired(true);
        qualifications.setId("qualificationsTextArea");
        qualifications.setValueChangeMode(ValueChangeMode.EAGER);
        qualifications.addValueChangeListener(event -> {
            if(!PatternMatching.checkPattern("[a-zA-Z\\d\\s]{1,256}", event.getValue())) {
                qualifications.setErrorMessage("Bitte geben Sie gültige Qualifikationen an");
                qualifications.setInvalid(true);
            } else {
                qualifications.setInvalid(false);
            }
        });

        TextArea work_description = new TextArea(this.getTranslation("view.CreateAdvertisementView.work-description"));
        work_description.setRequired(true);
        work_description.setId("workDescriptionTextArea");
        work_description.setValueChangeMode(ValueChangeMode.EAGER);
        work_description.addValueChangeListener(event -> {
            if(!PatternMatching.checkPattern("[a-zA-Z\\d\\s]{1,256}", event.getValue())) {
                work_description.setErrorMessage("Bitte geben Sie eine gültige Beschreibung an");
                work_description.setInvalid(true);
            } else {
                work_description.setInvalid(false);
            }
        });

        TextArea benefits = new TextArea(this.getTranslation("view.CreateAdvertisementView.benefits.label"));
        benefits.setRequired(false);
        benefits.setId("benefitsTextArea");

        Label space = new Label("");
        space.setHeight("1em");

        //advertisement_category_id.setItemLabelGenerator();

        Button createAdvertisementButton = new Button(this.getTranslation("view.CreateAdvertisementView.button.text"));
        createAdvertisementButton.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        createAdvertisementButton.setId("createAdvertisementButton");

        createAdvertisementButton.addClickListener(e -> {
            CompanyDTO currentUser = (CompanyDTO) UI.getCurrent().getSession().getAttribute(SessionKeyStrings.CURRENT_USER);
            boolean failed = true;
            try {
                advertisementControl.createAdvertisement(
                        currentUser,
                        null,
                        AdvertisementFactory.getIndex(categories,advertisementType),
                        jobTitle.getValue(),
                        LocalDate.now(),
                        start_off_date.getValue(),
                        qualifications.getValue(),
                        work_description.getValue(),
                        benefits.getValue().equals("") ? null : benefits.getValue(),
                        work_hours.getValue(),
                        min_salary.getValue().equals("") ? null : Double.parseDouble(min_salary.getValue()),
                        max_salary.getValue().equals("") ? null : Double.parseDouble(max_salary.getValue()),
                        AdvertisementFactory.getIndex(employment_types,employmentType));
                failed = false;
                UI.getCurrent().navigate(CompanyMainView.class);
                } catch (AdvertisementCategoryInvalidException ex) {
                    advertisementType.setErrorMessage("Bitte wählen Sie einen gültigen Anzeigentyp aus");
                    advertisementType.setInvalid(true);
                } catch (EmploymentTypeInvalidException ex) {
                    employmentType.setErrorMessage("Bitte wählen Sie ein gültiges Arbeitsverhältnis aus");
                    employmentType.setInvalid(true);
                } catch (MinSalarayInvalidException ex) {
                    min_salary.setErrorMessage("Bitte geben Sie einen gültigen minimalen Lohn an");
                    min_salary.setInvalid(true);
                } catch (MaxSalaryInvalidException ex) {
                    max_salary.setErrorMessage("Bitte geben Sie einen gültigen maximalen Lohn an");
                    max_salary.setInvalid(true);
                } catch (StartOffDateInvalidException ex) {
                    start_off_date.setErrorMessage("Bitte geben Sie ein gültigen Einstiegsdatum an");
                    start_off_date.setInvalid(true);
                } catch (TitleInvalidException ex) {
                    jobTitle.setErrorMessage("Bitte geben Sie ein gültigen Titel an");
                    jobTitle.setInvalid(true);
                } catch (DescriptionInvalidException ex) {
                    work_description.setErrorMessage("Bitte geben Sie eine gültigen Beschreibung an");
                    work_description.setInvalid(true);
                } catch (QualificationsInvalidException ex) {
                    qualifications.setErrorMessage("Bitte geben Sie gültige Qualifikationen an");
                    qualifications.setInvalid(true);
                } catch (WorkHoursInvalidException ex) {
                    work_hours.setErrorMessage("Bitte geben Sie gültige Arbeitszeiten an");
                    work_hours.setInvalid(true);
                } catch (Exception exception) {
                    jobTitle.setErrorMessage("Bitte geben Sie eine gültige Anzeige an");
                    jobTitle.setInvalid(true);
                    exception.printStackTrace();
                } finally {
                    if(failed) {
                        NotificationComponent.createNotificationComponent("Speichern fehlgeschlagen");
                    }
                }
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
