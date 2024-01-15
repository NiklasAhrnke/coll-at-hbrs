package de.hbrs.inf.inf_se2_wise23_teamname_not_found.views;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.radiobutton.RadioButtonGroup;
import com.vaadin.flow.component.radiobutton.RadioGroupVariant;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.Route;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.Roles;
import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.radiobutton.RadioButtonGroup;
import com.vaadin.flow.component.radiobutton.RadioGroupVariant;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.textfield.TextField;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.Roles;
import javax.annotation.security.RolesAllowed;

import javax.annotation.security.RolesAllowed;
@Route(value = "EditAdvertisement", layout = MainLayout.class)
@RolesAllowed({Roles.COMPANY})
public class EditAdvertisementView2 extends Composite<VerticalLayout> {
  public EditAdvertisementView2() {
      //radiobutton
      RadioButtonGroup<String> radioGroup = new RadioButtonGroup<>();
      radioGroup.addThemeVariants(RadioGroupVariant.LUMO_VERTICAL);
      radioGroup.setLabel("Anzeigetyp");
      radioGroup.setItems("Berufseinsteiger", "Praktikum", "Abschlussarbeit");

      H2 title = new H2();
      title.setText("Anzeige bearbeiten");

      TextField titel = new TextField("Titel");
      TextField work_hours = new TextField("Arbeitszeiten");
      TextField salary = new TextField("Gehalt");
      DatePicker arbeitsbeginn = new DatePicker("Arbeitsbeginn");
      TextField timeLimit = new TextField("Befristet bis");
      TextArea qualifications = new TextArea("Qualifikationen");
      TextArea work_description = new TextArea("Tätigkeitsbeschreibung");

      Label space = new Label("");
      space.setHeight("1em");


      Button createAdvertisementButton = new Button("Änderungen speichern");
      createAdvertisementButton.addThemeVariants(ButtonVariant.LUMO_PRIMARY);



      FormLayout formlayout = new FormLayout();
      formlayout.add(title, titel, work_hours, salary, arbeitsbeginn, timeLimit, qualifications, work_description, space, createAdvertisementButton);
      formlayout.setColspan(title, 4);
      formlayout.setColspan(titel, 4);
      formlayout.setColspan(work_hours, 1);
      formlayout.setColspan(salary, 1);
      formlayout.setColspan(arbeitsbeginn, 1);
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
  }

