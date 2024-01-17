package de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.components;

import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.RouteParameters;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.AdvertisementDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.student.ApplicationView;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.student.MainView;

import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

public class AdvertisementDetailsComponent {

    private static final String PATTERN_FORMAT = "dd.MM.yyyy";
    private static DateTimeFormatter formatter = DateTimeFormatter.ofPattern(PATTERN_FORMAT).withZone(ZoneId.systemDefault());

    public static void createAdvertisementDetailsComponent(AdvertisementDTO advertisement) {

        //Header
        Dialog advertisementDetails = new Dialog();
        advertisementDetails.setHeaderTitle(advertisement.getTitle());

        //Dialog Content
        //First Row
        HorizontalLayout firstRow = new HorizontalLayout();
        TextField employmentType = new TextField("Arbeitsverhältnis");
        employmentType.setValue(new String (String.valueOf(advertisement.getEmploymentType().getName())));
        employmentType.setReadOnly(true);
        TextField minSalary = new TextField("Minimum Gehalt");
        minSalary.setValue(advertisement.getMinSalary().toString() + "€ pro Stunde");
        minSalary.setReadOnly(true);
        TextField maxSalary = new TextField("Maximum Gehalt");
        maxSalary.setValue(advertisement.getMaxSalary().toString() + "€ pro Stunde");
        maxSalary.setReadOnly(true);
        TextField startOffDate = new TextField("Arbeitsbeginn");
        startOffDate.setValue(formatter.format(advertisement.getStartOffDate()));
        startOffDate.setReadOnly(true);
        firstRow.add(employmentType, minSalary, maxSalary, startOffDate);

        //Second Row
        TextArea qualifications = new TextArea("Qualifikationen");
        qualifications.setValue(advertisement.getQualifications());
        qualifications.setReadOnly(true);
        qualifications.setWidthFull();
        TextArea workDescription = new TextArea("Tätigkeitsbeschreibung");
        workDescription.setValue(advertisement.getWorkDescription());
        workDescription.setReadOnly(true);
        workDescription.setWidthFull();
        TextArea benefits = new TextArea("Vorteile");
        benefits.setValue(advertisement.getBenefits());
        benefits.setReadOnly(true);
        benefits.setWidthFull();

        //Third Row
        TextField company = new TextField("Unternehmen");
        company.setValue(advertisement.getCompany().getName());
        company.setReadOnly(true);

        VerticalLayout dialogLayout = new VerticalLayout();
        dialogLayout.add(firstRow, qualifications, workDescription, benefits, company);
        advertisementDetails.add(dialogLayout);

        //Footer
        Button apply = new Button("Bewerben");
        apply.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        apply.addClickListener(event -> {
            advertisementDetails.close();
            var adId = String.valueOf(advertisement.getAdvertisementID());
            UI.getCurrent().navigate(ApplicationView.class, new RouteParameters("advertisementID", adId));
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
