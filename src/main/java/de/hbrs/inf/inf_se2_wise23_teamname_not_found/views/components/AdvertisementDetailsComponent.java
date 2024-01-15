package de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.components;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.textfield.TextField;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.AdvertisementDTO;

public class AdvertisementDetailsComponent {

    public static void createAdvertisementDetailsComponent(AdvertisementDTO advertisement) {

        //Header
        Dialog advertisementDetails = new Dialog();
        advertisementDetails.setHeaderTitle("Softwareentwickler - Künstliche Intelligenz (KI) (m/w/d)");

        //Dialog Content
        //First Row
        HorizontalLayout firstRow = new HorizontalLayout();
        TextField arbeitsverhältnis = new TextField("Arbeitsverhältnis");
        arbeitsverhältnis.setValue("Vollzeit");
        arbeitsverhältnis.setReadOnly(true);
        TextField min_gehalt = new TextField("Minimum Gehalt");
        min_gehalt.setValue("12€ pro Stunde");
        min_gehalt.setReadOnly(true);
        TextField max_gehalt = new TextField("Maximum Gehalt");
        max_gehalt.setValue("14€ pro Stunde");
        max_gehalt.setReadOnly(true);
        TextField arbeitsbeginn = new TextField("Arbeitsbeginn");
        arbeitsbeginn.setValue("01.12.2023");
        arbeitsbeginn.setReadOnly(true);
        firstRow.add(arbeitsverhältnis, min_gehalt, max_gehalt, arbeitsbeginn);

        //Second Row
        TextArea qualifikationen = new TextArea("Qualifikationen");
        qualifikationen.setValue("Lorem ipsum dolor sit amet, consetetur sadipscing elitr, sed diam nonumy eirmod tempor invidunt ut labore et dolore magna aliquyam erat, sed diam voluptua. At vero eos et accusam et justo duo dolores et ea rebum. Stet clita kasd gubergren, no sea takimata sanctus est Lorem ipsum dolor sit amet.");
        qualifikationen.setReadOnly(true);
        qualifikationen.setWidthFull();
        TextArea tätigkeitsbeschreibung = new TextArea("Tätigkeitsbeschreibung");
        tätigkeitsbeschreibung.setValue("Lorem ipsum dolor sit amet, consetetur sadipscing elitr, sed diam nonumy eirmod tempor invidunt ut labore et dolore magna aliquyam erat, sed diam voluptua. At vero eos et accusam et justo duo dolores et ea rebum. Stet clita kasd gubergren, no sea takimata sanctus est Lorem ipsum dolor sit amet.");
        tätigkeitsbeschreibung.setReadOnly(true);
        tätigkeitsbeschreibung.setWidthFull();
        TextArea vorteile = new TextArea("Vorteile");
        vorteile.setValue("Lorem ipsum dolor sit amet, consetetur sadipscing elitr, sed diam nonumy eirmod tempor invidunt ut labore et dolore magna aliquyam erat, sed diam voluptua. At vero eos et accusam et justo duo dolores et ea rebum. Stet clita kasd gubergren, no sea takimata sanctus est Lorem ipsum dolor sit amet.");
        vorteile.setReadOnly(true);
        vorteile.setWidthFull();

        //Third Row
        TextField unternehmen = new TextField("Unternehmen");
        unternehmen.setValue("Cyberdyne Systems");
        unternehmen.setReadOnly(true);

        VerticalLayout dialogLayout = new VerticalLayout();
        dialogLayout.add(firstRow, qualifikationen, tätigkeitsbeschreibung, vorteile, unternehmen);
        advertisementDetails.add(dialogLayout);

        //Footer
        Button apply = new Button("Bewerben");
        apply.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        apply.addClickListener(event -> {
            //TODO: Navigate to ApplicationView
        });

        Button back = new Button("Zurück");
        back.addClickListener(event -> {
            advertisementDetails.close();
        });

        Button report = new Button("Melden");
        report.addThemeVariants(ButtonVariant.LUMO_PRIMARY, ButtonVariant.LUMO_ERROR);
        report.getStyle().set("margin-right", "auto");
        report.addClickListener(event -> {
            //TODO: implement report function
        });

        advertisementDetails.getFooter().add(report, back, apply);

        advertisementDetails.open();



    }

}
