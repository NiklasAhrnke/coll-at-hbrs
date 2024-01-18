package de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.components;

import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.html.Anchor;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.RouteParameters;
import com.vaadin.flow.server.StreamResource;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.ApplicationDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.ChatView;

import java.io.ByteArrayInputStream;
import java.util.Objects;

public class ApplicationDetailsComponent {

    public static void createApplicationDetailsComponent(ApplicationDTO application) {

        //Header
        Dialog applicationDetails = new Dialog();
        applicationDetails.setHeaderTitle(application.getTitle());

        //Dialog Content
        //First Row
        TextField firstName = new TextField("Vorname");
        firstName.setValue(application.getStudent().getFirstName());
        firstName.setReadOnly(true);
        TextField lastName = new TextField("Nachname");
        lastName.setValue(application.getStudent().getLastName());
        lastName.setReadOnly(true);

        //Second Row
        TextField degreeProgram = new TextField("Studiengang");
        degreeProgram.setValue(application.getStudent().getDegreeProgram());
        degreeProgram.setReadOnly(true);
        TextField dateOfBirth = new TextField("Geburtsdatumn");
        dateOfBirth.setValue(application.getStudent().getDateOfBirth().toString());
        dateOfBirth.setReadOnly(true);

        //Third Row
        TextField postalCode = new TextField("PLZ");
        postalCode.setValue(application.getStudent().getPostalCode());
        postalCode.setReadOnly(true);
        TextField town = new TextField("Stadt");
        town.setValue(application.getStudent().getTown());
        town.setReadOnly(true);

        //Fourth Row
        TextField street = new TextField("Straße");
        street.setValue(application.getStudent().getStreet());
        street.setReadOnly(true);
        TextField houseNumber = new TextField("Hausnummer");
        houseNumber.setValue(application.getStudent().getHouseNumber());
        houseNumber.setReadOnly(true);

        //Fifth Row
        TextField email = new TextField("Email");
        email.setValue(application.getStudent().getEmail());
        email.setReadOnly(true);
        TextField phone_number = new TextField("Telefonnummer");
        phone_number.setValue(Objects.requireNonNullElse(application.getStudent().getPhone_number(), ""));
        phone_number.setReadOnly(true);

        //Sixth Row
        TextArea applicationLetter = new TextArea("Bewerbungsschreiben");
        applicationLetter.setValue(Objects.requireNonNullElse(application.getApplicationLetter(), ""));
        applicationLetter.setReadOnly(true);

        Label spacer = new Label("");
        spacer.setHeight("1em");

        Anchor spaceDownload = new Anchor("", "Lebenslauf herunterladen");
        spaceDownload.setVisible(false);

        //Seventh Row
        Button downloadCurriculumVitae = new Button("Download-Link für Lebenslauf erstellen");
        downloadCurriculumVitae.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        downloadCurriculumVitae.addClickListener(event -> {
            StreamResource resource = new StreamResource("lebenslauf.pdf",
                    () -> {
                        var data = application.getCurriculumVitae().getCurriculumVitaeData();
                        return new ByteArrayInputStream(data);
                    });
            resource.setContentType("application/pdf");
            spaceDownload.setHref(resource);
            spaceDownload.setId("space-link");
            spaceDownload.setVisible(true);
        });
        if(application.getCurriculumVitae() == null) {
           downloadCurriculumVitae.setVisible(false);
        }


        FormLayout dialogLayout = new FormLayout();
        dialogLayout.add(firstName, lastName, degreeProgram, dateOfBirth, postalCode, town, street, houseNumber, email, phone_number, applicationLetter, spacer, downloadCurriculumVitae, spaceDownload);
        dialogLayout.setColspan(firstName, 2);
        dialogLayout.setColspan(lastName, 2);
        dialogLayout.setColspan(degreeProgram, 2);
        dialogLayout.setColspan(dateOfBirth, 2);
        dialogLayout.setColspan(postalCode, 1);
        dialogLayout.setColspan(town, 3);
        dialogLayout.setColspan(street, 3);
        dialogLayout.setColspan(houseNumber, 1);
        dialogLayout.setColspan(email, 2);
        dialogLayout.setColspan(phone_number, 2);
        dialogLayout.setColspan(applicationLetter, 4);
        dialogLayout.setColspan(downloadCurriculumVitae, 4);
        dialogLayout.setResponsiveSteps(new FormLayout.ResponsiveStep("500px", 4));
        dialogLayout.setSizeFull();

        applicationDetails.add(dialogLayout);

        //Footer
        Button answer = new Button("Antworten");
        answer.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        answer.addClickListener(event -> {
            var param = new RouteParameters("peerUUID", String.valueOf(application.getStudent().getUserId()));
            UI.getCurrent().navigate(ChatView.class, param);
            applicationDetails.close();
        });

        Button back = new Button("Zurück");
        back.addClickListener(event -> {
            applicationDetails.close();
        });

        applicationDetails.getFooter().add(back, answer);

        applicationDetails.setMaxWidth("40%");
        applicationDetails.open();
    }
}
