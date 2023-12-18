package de.hbrs.inf.inf_se2_wise23_teamname_not_found.views;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.Text;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.HasDynamicTitle;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.server.auth.AnonymousAllowed;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.Roles;

import javax.annotation.security.RolesAllowed;

@Route(value = "TestBewerbung", layout = MainLayout.class)
@AnonymousAllowed
@RolesAllowed({Roles.STUDENT})
public class ApplicationView extends Composite<VerticalLayout> implements HasDynamicTitle {
    @Override
    public String getPageTitle() {
        return this.getTranslation("view.CreateAdvertisementView.title");
    }

    H2 title = new H2();
    TextField firstName = new TextField();
    TextField lastName = new TextField();
    TextField degreeProgramme = new TextField();
    TextField email = new TextField();
    TextField telephoneNumber = new TextField();
    TextArea applicationLetter = new TextArea();
    Button apply = new Button();

    public ApplicationView(){

        title.setText("Bewerbung zum [Titel der Stellenanzeige]");

        firstName.setReadOnly(true);
        firstName.setLabel("Vorname");
        firstName.setValue("[Vorname hier]");

        lastName.setReadOnly(true);
        lastName.setLabel("Nachname");
        lastName.setValue("[Nachname hier]");

        degreeProgramme.setReadOnly(true);
        degreeProgramme.setLabel("Studiengang");
        degreeProgramme.setValue("[Studiengang hier]");

        email.setReadOnly(true);
        email.setLabel("Email");
        email.setValue("[Email hier]");

        telephoneNumber.setReadOnly(true);
        telephoneNumber.setLabel("Telefonnummer");
        telephoneNumber.setValue("[Telefonnummer hier]");

        applicationLetter.setRequired(true);
        applicationLetter.setLabel("Bewerbungsschreiben");
        applicationLetter.setWidth("40%");

        apply.setText("Bewerben");
        apply.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        apply.addClickListener(event -> {
            //TODO
        });

        VerticalLayout layout = new VerticalLayout();
        layout.add(title, firstName, lastName, degreeProgramme, email, telephoneNumber, applicationLetter, apply);
        layout.setSpacing(false);


        this.getContent().add(layout);
        //this.getContent().setSizeFull();
        //this.getContent().setAlignItems(FlexComponent.Alignment.CENTER);
        //this.getContent().setJustifyContentMode(FlexComponent.JustifyContentMode.CENTER);



    }
}
