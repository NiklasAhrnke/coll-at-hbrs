package de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.components;

import com.vaadin.flow.component.Text;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.RouteParameters;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.ReportControl;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.AdvertisementDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.company.CompanyProfil2View;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.StudentDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.ReportError;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.SessionKeyStrings;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.student.ApplicationView;

import lombok.AllArgsConstructor;

import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Set;

@AllArgsConstructor
public class AdvertisementDetailsComponent {

    private static final String PATTERN_FORMAT = "dd.MM.yyyy";
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern(PATTERN_FORMAT).withZone(ZoneId.systemDefault());

    public static void createAdvertisementDetailsComponent(ReportControl reportControl, AdvertisementDTO advertisement) {
        //Header
        Dialog advertisementDetails = new Dialog();
        advertisementDetails.setHeaderTitle(advertisement.getTitle());

        String[] categories = {"Vollzeit", "Teilzeit", "Minijob"};

        //Dialog Content
        //First Row
        HorizontalLayout firstRow = new HorizontalLayout();
        TextField employmentType = new TextField("Arbeitsverhältnis");
        employmentType.setValue(categories[(int) advertisement.getEmploymentType().getName()]);
        employmentType.setReadOnly(true);
        TextField minSalary = new TextField("Minimum Gehalt");
        minSalary.setValue(advertisement.getMinSalary() == null ? "" : advertisement.getMinSalary().toString() + "€ pro Stunde");
        minSalary.setReadOnly(true);
        TextField maxSalary = new TextField("Maximum Gehalt");
        maxSalary.setValue(advertisement.getMaxSalary() == null ? "" : advertisement.getMaxSalary().toString() + "€ pro Stunde");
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
        benefits.setValue(advertisement.getBenefits() == null ? "" : advertisement.getBenefits());
        benefits.setReadOnly(true);
        benefits.setWidthFull();

        //Third Row
        Button company = new Button("Profil anzeigen von " + advertisement.getCompany().getName());
        company.addClickListener(event -> {
            var companyId = String.valueOf(advertisement.getCompany().getCompanyID());
            UI.getCurrent().navigate(CompanyProfil2View.class, new RouteParameters("companyId", companyId));
            advertisementDetails.close();
        });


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
        back.addClickListener(event -> advertisementDetails.close());

        Button report = new Button("Melden");
        report.addThemeVariants(ButtonVariant.LUMO_PRIMARY, ButtonVariant.LUMO_ERROR);
        report.getStyle().set("margin-right", "auto");

        report.addClickListener(event -> {
            Set<ReportError> errors = reportControl.report(advertisement.getCompany(), (StudentDTO) UI.getCurrent().getSession().getAttribute(SessionKeyStrings.CURRENT_USER));

            for (ReportError error : errors) {
                if(error.equals(ReportError.ALREADY_REPORTED)) {
                    NotificationComponent.createNotificationComponent("Sie haben den Nutzer bereits Reportet");
                }

                if(error.equals(ReportError.USER_ALREADY_DEPRECATED)) {
                    NotificationComponent.createNotificationComponent("Der User wurde bereits gesperrt");
                }
            }
            if(errors.isEmpty()) {
                Notification errorNotification = new Notification();
                errorNotification.addThemeVariants(NotificationVariant.LUMO_SUCCESS);
                Button closeButton = new Button(new Icon("lumo", "cross"));
                closeButton.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
                closeButton.getElement().setAttribute("aria-label", "Close");
                closeButton.addClickListener(clickEvent -> {
                    errorNotification.close();
                });
                errorNotification.add(new HorizontalLayout(new Div(new Text("Erfolgreich gemeldet"))), closeButton);
                errorNotification.setPosition(Notification.Position.BOTTOM_END);
                errorNotification.setDuration(3000);
                errorNotification.open();
            }
        });

        advertisementDetails.getFooter().add(report, back, apply);

        advertisementDetails.open();



    }

}
