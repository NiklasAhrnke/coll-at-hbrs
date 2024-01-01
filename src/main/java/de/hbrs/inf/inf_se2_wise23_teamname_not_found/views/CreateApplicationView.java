package de.hbrs.inf.inf_se2_wise23_teamname_not_found.views;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.Text;
import com.vaadin.flow.component.UI;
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

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.StudentDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.AdvertisementRepository;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.ApplicationRepository;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.PatternType;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.Roles;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.SessionKeyStrings;

import javax.annotation.security.RolesAllowed;

import java.util.UUID;
import java.util.regex.Pattern;

@Route("apply/:advertisementID")
@RolesAllowed(Roles.STUDENT)
public class CreateApplicationView extends Composite<VerticalLayout> implements HasDynamicTitle, BeforeEnterObserver {

    private String advertisementID;

    private AdvertisementRepository advertisementRepository;
    private final ApplicationRepository applicationRepository;

    private final Binder<StudentDTO> binder = new Binder<>(StudentDTO.class);

    @Override
    public String getPageTitle() {
        return null;
    }

    @Override
    public void beforeEnter(BeforeEnterEvent event) {
        event.getRouteParameters().get("advertisementID").ifPresent(parameter -> this.advertisementID = parameter);

        createView();
    }

    public CreateApplicationView(AdvertisementRepository advertisementRepository, ApplicationRepository applicationRepository) {
        this.advertisementRepository = advertisementRepository;
        this.applicationRepository = applicationRepository;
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
        upload.addSucceededListener(event -> {

        });

        TextArea description = new TextArea();

        this.binder.setBean(student);
        this.binder.bindInstanceFields(this);

        this.getContent().add(name, surname, degreeProgram, email, phone, upload, description);
    }
}
