package de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.student;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.BeforeEnterObserver;
import com.vaadin.flow.router.HasDynamicTitle;
import com.vaadin.flow.router.Route;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.ApplicationControl;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.ChatControl;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.StudentDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.Advertisement;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.AdvertisementRepository;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.ApplicationError;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.PatternType;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.Roles;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.SessionKeyStrings;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.components.MainLayout;

import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;

import javax.annotation.security.RolesAllowed;

import java.util.Set;
import java.util.UUID;
import java.util.regex.Pattern;

@Route(value = "apply/:advertisementID", layout = MainLayout.class)
@RolesAllowed({Roles.STUDENT})
@AllArgsConstructor
public class ApplicationView extends Composite<VerticalLayout> implements HasDynamicTitle, BeforeEnterObserver {

    private final AdvertisementRepository advertisementRepository;

    private final ApplicationControl applicationControl;

    @Autowired
    private final ChatControl chatControl;

    @Override
    public String getPageTitle() {
        return this.getTranslation("view.CreateAdvertisementView.title");
    }

    @Override
    public void beforeEnter(BeforeEnterEvent event) {
        String advertisementID = event.getRouteParameters().get("advertisementID").orElse(null);

        createView(advertisementID);
    }

    public void createView(String advertisementID) {
        Pattern pattern = Pattern.compile(PatternType.getUUID_PATTERN());
        if(advertisementID == null || !pattern.matcher(advertisementID).matches() || !this.advertisementRepository.existsByAdvertisementId(UUID.fromString(advertisementID))) {
            UI.getCurrent().navigate(MainView.class);
            return;
        }

        Advertisement advertisement = this.advertisementRepository.findAdvertisementByAdvertisementId(UUID.fromString(advertisementID));

        StudentDTO student =  (StudentDTO) UI.getCurrent().getSession().getAttribute(SessionKeyStrings.CURRENT_USER);

        Binder<StudentDTO> binder = new Binder<>(StudentDTO.class);

        H2 title = new H2();
        title.setText("Bewerbung zum " + advertisement.getTitle());

        TextField firstName = new TextField();
        firstName.setReadOnly(true);
        firstName.setLabel("Vorname");
        binder.forField(firstName)
                .bind(StudentDTO::getFirstName, null);

        TextField lastName = new TextField();
        lastName.setReadOnly(true);
        lastName.setLabel("Nachname");
        binder.forField(lastName)
                .bind(StudentDTO::getLastName, null);

        TextField degreeProgramme = new TextField();
        degreeProgramme.setReadOnly(true);
        degreeProgramme.setLabel("Studiengang");
        binder.forField(degreeProgramme)
                .bind(StudentDTO::getDegreeProgram, null);

        TextField email = new TextField();
        email.setReadOnly(true);
        email.setLabel("Email");
        binder.forField(email)
                .bind(StudentDTO::getEmail, null);

        TextField telephoneNumber = new TextField();
        telephoneNumber.setReadOnly(true);
        telephoneNumber.setLabel("Telefonnummer");
        binder.forField(telephoneNumber)
                .bind(StudentDTO::getPhone_number, null);

        TextArea applicationLetter = new TextArea();
        applicationLetter.setRequired(true);
        applicationLetter.setLabel("Bewerbungsschreiben");
        applicationLetter.setWidth("100%");

        Button apply = new Button();

        apply.setText("Bewerben");
        apply.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        apply.addClickListener(event -> {
            Set<ApplicationError> errors = this.applicationControl.apply((StudentDTO) UI.getCurrent().getSession().getAttribute(SessionKeyStrings.CURRENT_USER), advertisementID, applicationLetter.getValue(), null);

            if(errors.isEmpty()) {
                var msg = String.format("Vielen Dank %s %s für ihre Bewerbung auf die Anzeige %s. Wir werden uns bei Ihnen melden.",  student.getFirstName(), student.getLastName(), advertisement.getTitle());
                chatControl.sendMessage(msg, advertisement.getCompany().getUser(), chatControl.getPeerUser2(student.getUserId()));
                UI.getCurrent().navigate(MainView.class);
                return;
            }

            for (ApplicationError error : errors) {
                if(error.equals(ApplicationError.INVALID_ADVERTISEMENT_ID)) {
                    UI.getCurrent().navigate(MainView.class);
                }

                if(error.equals(ApplicationError.Advertisement_Does_Not_Exist)) {
                    UI.getCurrent().navigate(MainView.class);
                }

                if(error.equals(ApplicationError.Subject_IS_EMPTY)) {
                    applicationLetter.setErrorMessage("Empty Subject");
                    applicationLetter.setInvalid(true);
                }

                if(error.equals(ApplicationError.DESCRIPTION_IS_EMPTY)) {
                    applicationLetter.setErrorMessage("Empty Description");
                    applicationLetter.setInvalid(true);
                }

                if(error.equals(ApplicationError.Already_Applied)) {
                    applicationLetter.setErrorMessage("Already Applied");
                    applicationLetter.setInvalid(true);
                }

                if(error.equals(ApplicationError.No_cV_found)) {
                    applicationLetter.setErrorMessage("No cV found");
                    applicationLetter.setInvalid(true);
                }
            }
        });

        binder.setBean(student);
        binder.bindInstanceFields(this);

        VerticalLayout layout = new VerticalLayout();
        layout.add(title, firstName, lastName, degreeProgramme, email, telephoneNumber, applicationLetter, apply);
        layout.setSpacing(false);
        layout.setAlignItems(FlexComponent.Alignment.STRETCH);
        layout.setWidth("70%");

        this.getContent().add(layout);
        this.getContent().setSizeFull();
        this.getContent().setAlignItems(FlexComponent.Alignment.CENTER);
        this.getContent().setJustifyContentMode(FlexComponent.JustifyContentMode.CENTER);
    }
}