package de.hbrs.inf.inf_se2_wise23_teamname_not_found.views;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.FlexComponent.Alignment;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.component.tabs.Tabs;
import com.vaadin.flow.component.textfield.EmailField;
import com.vaadin.flow.component.textfield.NumberField;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.component.avatar.Avatar;
import com.vaadin.flow.server.auth.AnonymousAllowed;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.component.orderedlayout.FlexComponent.JustifyContentMode;
import com.vaadin.flow.theme.lumo.LumoUtility.Gap;
import com.vaadin.flow.theme.lumo.LumoUtility.Padding;


@Route(value = "alleEinstellungen", layout = MainLayout.class)
@AnonymousAllowed
public class AppStudentView extends Composite<VerticalLayout> {
    public AppStudentView() {
        HorizontalLayout layoutRow = new HorizontalLayout();
        VerticalLayout layoutColumn2 = new VerticalLayout();
        VerticalLayout l1 = new VerticalLayout();
        HorizontalLayout layoutRow3 = new HorizontalLayout();
        //Avatar
        Avatar avatar = new Avatar();
        layoutRow3.add(avatar);

        //Felder
        TextField firstname = new TextField();
        TextField lastname = new TextField();
        DatePicker datePicker = new DatePicker("Geburtstagsdatum");
        datePicker.setAutoOpen(false);
        TextField matrNr = new TextField();
        NumberField telNr = new NumberField();
        EmailField email = new EmailField("Email Adresse");
        email.setValue("john.smith@example.com");

        //Tabs
        Tab tab1 = new Tab("Profil");
        Tab tab2 = new Tab("Unterlagen");
        Tab tab3 = new Tab("Aktuelle Bewerbungen");
        Tab tab4 = new Tab("Einstellungen");
        Tab tab5 = new Tab("Benachrichtigungen");
        Tabs tabs = new Tabs(tab1, tab2, tab3, tab4, tab5);
        tabs.setOrientation(Tabs.Orientation.VERTICAL);
        tabs.setHeight("240px");
        tabs.setWidth("240px");


        l1.add(tabs);
        l1.setAlignItems(Alignment.END);
        l1.setJustifyContentMode(JustifyContentMode.END);
        layoutRow.add(tabs);
        layoutColumn2.add(l1);
        this.getContent().add(layoutColumn2);

        //Botton
        HorizontalLayout layoutRow2 = new HorizontalLayout();
        Button buttonPrimary = new Button("Profil bearbeiten");
        Button buttonPrimary2 = new Button("Profil deaktivieren");


        getContent().setWidth("100%");
   /* getContent().getStyle().set("flex-grow", "1");
    layoutRow.setWidthFull();
    getContent().setFlexGrow(1.0, layoutRow);
    layoutRow.addClassName(Gap.MEDIUM);
    layoutRow.setWidth("100%");
    layoutRow.getStyle().set("flex-grow", "1");
    layoutRow.setAlignItems(Alignment.CENTER);
    layoutRow.setJustifyContentMode(JustifyContentMode.CENTER);
    layoutColumn2.setHeightFull();
    layoutRow.setFlexGrow(1.0, layoutColumn2);
    layoutColumn2.setWidth("100%");
    layoutColumn2.getStyle().set("flex-grow", "1");
    layoutColumn2.setAlignItems(Alignment.START);*/

//Felder
        avatar.setName("Firstname Lastname");
        avatar.setWidth("80px");
        avatar.setHeight("80px");
        firstname.setLabel("Vorname");
        firstname.setWidth("600px");
        lastname.setLabel("Nachname");
        lastname.setWidth("600px");
        telNr.setLabel("Telefonnummer");
        telNr.setWidth("600px");
        matrNr.setLabel("Matrikelnummer");
        matrNr.setWidth("600px");
        email.setLabel("E-Mail Adresse");
        email.setWidth("600px");
        datePicker.setLabel("Geburtstagsdatum");
        datePicker.setWidth("600px");


        layoutRow2.setWidthFull();
        layoutColumn2.setFlexGrow(1.0, layoutRow2);
        layoutRow2.addClassName(Gap.XSMALL);
        layoutRow2.addClassName(Padding.XSMALL);
        layoutRow2.setWidth("400px");
        layoutRow2.setSpacing(true);
        layoutRow2.getStyle().set("flex-grow", "1");
        buttonPrimary.setText("Profil deaktivieren");
        layoutRow2.setAlignSelf(FlexComponent.Alignment.CENTER, buttonPrimary);
        buttonPrimary.setWidth("min-content");
        buttonPrimary.addThemeVariants(ButtonVariant.LUMO_PRIMARY, ButtonVariant.LUMO_ERROR);
        buttonPrimary2.setText("Profil bearbeiten");
        layoutRow2.setAlignSelf(FlexComponent.Alignment.CENTER, buttonPrimary2);
        buttonPrimary2.setWidth("min-content");
        buttonPrimary2.addThemeVariants(ButtonVariant.LUMO_PRIMARY, ButtonVariant.LUMO_SUCCESS);
        getContent().add(layoutRow);

        layoutRow.add(layoutColumn2);
        layoutColumn2.add(avatar);
        layoutColumn2.add(firstname);
        layoutColumn2.add(lastname);
        layoutColumn2.add(datePicker);
        layoutColumn2.add(matrNr);
        layoutColumn2.add(email);
        layoutColumn2.add(telNr);
        layoutColumn2.add(layoutRow2);
        layoutRow2.add(buttonPrimary);
        layoutRow2.add(buttonPrimary2);



    }
}




