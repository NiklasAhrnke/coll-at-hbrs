package de.hbrs.inf.inf_se2_wise23_teamname_not_found.views;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.Text;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.component.upload.Upload;
import com.vaadin.flow.component.upload.receivers.MemoryBuffer;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.BeforeEnterObserver;
import com.vaadin.flow.router.HasDynamicTitle;
import com.vaadin.flow.router.Route;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.ApplicationControl;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.StudentDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.AdvertisementRepository;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.ApplicationError;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.PatternType;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.Roles;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.SessionKeyStrings;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.student.MainView;

import javax.annotation.security.RolesAllowed;

import java.io.IOException;
import java.util.Set;
import java.util.UUID;
import java.util.regex.Pattern;

@Route("apply/:advertisementID")
@RolesAllowed(Roles.STUDENT)
public class CreateApplicationView extends Composite<VerticalLayout> implements HasDynamicTitle, BeforeEnterObserver {

    private String advertisementID;

    private final AdvertisementRepository advertisementRepository;

    private final ApplicationControl applicationControl;

    private byte[] cV;

    private final Binder<StudentDTO> binder = new Binder<>(StudentDTO.class);

    @Override
    public String getPageTitle() {
        return this.getTranslation("view.createApplicationView.title", this.advertisementRepository.findAdvertisementByAdvertisementId(UUID.fromString(advertisementID)).getTitle());
    }

    @Override
    public void beforeEnter(BeforeEnterEvent event) {
        event.getRouteParameters().get("advertisementID").ifPresent(parameter -> this.advertisementID = parameter);

        createView();
    }

    public CreateApplicationView(AdvertisementRepository advertisementRepository, ApplicationControl applicationControl) {
        this.advertisementRepository = advertisementRepository;
        this.applicationControl = applicationControl;
    }

    public void createView() {
        Pattern pattern = Pattern.compile(PatternType.getUUID_PATTERN());
        if(this.advertisementID == null || !pattern.matcher(this.advertisementID).matches() || !this.advertisementRepository.existsByAdvertisementId(UUID.fromString(this.advertisementID))) {
            //TODO Show Error Page
            Text text = new Text("Error!");
            this.getContent().add(text);
            return;
        }

        StudentDTO student =  (StudentDTO) UI.getCurrent().getSession().getAttribute(SessionKeyStrings.CURRENT_USER);

        TextField name = new TextField();
        name.setReadOnly(true);

        binder.forField(name)
                .bind(StudentDTO::getFirstName, null);

        TextField surname = new TextField();
        surname.setReadOnly(true);

        binder.forField(surname)
                .bind(StudentDTO::getLastName, null);

        TextField degreeProgram = new TextField();
        degreeProgram.setReadOnly(true);

        binder.forField(degreeProgram)
                .bind(StudentDTO::getDegreeProgram, null);

        TextField email = new TextField();
        email.setReadOnly(true);

        binder.forField(email)
                .bind(StudentDTO::getEmail, null);

        TextField phone = new TextField();
        phone.setReadOnly(true);

        binder.forField(phone)
                .bind(StudentDTO::getPhone_number, null);

        MemoryBuffer memoryBuffer = new MemoryBuffer();
        Upload upload = new Upload(memoryBuffer);
        upload.setAcceptedFileTypes("application/pdf");
        upload.addSucceededListener(event -> {
            try {
                this.cV = memoryBuffer.getInputStream().readAllBytes();

            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });

        TextField subject = new TextField();
        subject.setLabel("Titel");

        TextArea description = new TextArea();

        Button send = new Button();
        send.setText("Absenden");

        send.addClickListener(event -> {
            Set< ApplicationError> errors = this.applicationControl.apply((StudentDTO) UI.getCurrent().getSession().getAttribute(SessionKeyStrings.CURRENT_USER), advertisementID, subject.getValue(), description.getValue(), cV);

            if(errors.isEmpty()) {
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
                    subject.setErrorMessage("Empty Subject");
                    subject.setInvalid(true);
                }

                if(error.equals(ApplicationError.DESCRIPTION_IS_EMPTY)) {
                    description.setErrorMessage("Empty Description");
                    description.setInvalid(true);
                }

                if(error.equals(ApplicationError.Already_Applied)) {
                    subject.setErrorMessage("Already Applied");
                    subject.setInvalid(true);
                }

                if(error.equals(ApplicationError.No_cV_found)) {
                    description.setErrorMessage("No cV found");
                    description.setInvalid(true);
                }
            }
        });

        send.setId("sendApplication");

        this.binder.setBean(student);
        this.binder.bindInstanceFields(this);

        FormLayout formLayout = new FormLayout();
        formLayout.add(name, surname, degreeProgram, email, phone, subject, description, upload, send);

        formLayout.setColspan(subject, 2);
        formLayout.setColspan(description, 2);
        formLayout.setColspan(upload, 2);

        this.getContent().add(formLayout);
    }
}
