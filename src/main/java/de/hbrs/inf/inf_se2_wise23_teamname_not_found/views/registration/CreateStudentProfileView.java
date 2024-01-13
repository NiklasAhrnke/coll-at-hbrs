package de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.registration;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.Text;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.EmailField;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.component.upload.Upload;
import com.vaadin.flow.component.upload.receivers.MemoryBuffer;
import com.vaadin.flow.router.*;
import com.vaadin.flow.server.auth.AnonymousAllowed;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.RegistrationControl;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.exception.*;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.ProvisionalUserDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.SessionKeyStrings;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.MainView;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.components.NotificationComponent;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.login.LoginView;

@Route("profile/create/student")
@AnonymousAllowed
public class CreateStudentProfileView extends Composite<VerticalLayout> implements HasDynamicTitle, BeforeEnterObserver, BeforeLeaveObserver {

    private final RegistrationControl registrationControl;

    @Override
    public String getPageTitle() {
        return this.getTranslation("view.createStudentProfile.title");
    }

    private byte[] picture;
    private byte[] cV;

    public CreateStudentProfileView(RegistrationControl registrationControl) {
        this.registrationControl = registrationControl;

        H2 title = new H2();
        title.setText(this.getTranslation("view.createStudentProfile.title"));

        TextField firstname = new TextField();
        firstname.setLabel(this.getTranslation("view.createStudentProfile.firstname.label"));
        firstname.setMaxLength(64);
        firstname.setRequired(true);
        firstname.setId("firstnameTextField");

        TextField lastname = new TextField();
        lastname.setLabel(this.getTranslation("view.createStudentProfile.lastname.label"));
        lastname.setMaxLength(64);
        lastname.setRequired(true);
        lastname.setId("lastnameTextField");

        TextField studyProgramme = new TextField();
        studyProgramme.setLabel(this.getTranslation("view.createStudentProfile.studyProgramme.label"));
        studyProgramme.setMaxLength(256);
        studyProgramme.setRequired(true);
        studyProgramme.setId("studyProgrammeTextField");

        DatePicker dateOfBirth = new DatePicker();
        dateOfBirth.setLabel(this.getTranslation("view.createStudentProfile.dateOfBirth.label"));
        dateOfBirth.setRequired(true);
        dateOfBirth.setId("dateOfBirthDatePicker");

        TextField matriculationNumber = new TextField();
        matriculationNumber.setLabel(this.getTranslation("view.createStudentProfile.matriculationNumber.label"));
        matriculationNumber.setMaxLength(7);
        matriculationNumber.setRequired(true);
        matriculationNumber.setId("matriculationNumberTextField");

        TextArea description = new TextArea();
        description.setLabel(this.getTranslation("view.createStudentProfile.description.label"));
        description.setMaxLength(4096);
        description.setRequired(false);
        description.setHeight("10em");
        description.setId("descriptionTextArea");

        TextField zipcode = new TextField();
        zipcode.setLabel(this.getTranslation("view.createStudentProfile.zipcode.label"));
        zipcode.setMaxLength(8);
        zipcode.setRequired(true);
        zipcode.setId("zipcodeTextField");

        TextField city = new TextField();
        city.setLabel(this.getTranslation("view.createStudentProfile.city.label"));
        city.setMaxLength(64);
        city.setRequired(true);
        city.setId("cityTextField");

        TextField street = new TextField();
        street.setLabel(this.getTranslation("view.createStudentProfile.street.label"));
        street.setMaxLength(256);
        street.setRequired(true);
        street.setId("streetTextField");

        TextField houseNumber = new TextField();
        houseNumber.setLabel(this.getTranslation("view.createStudentProfile.houseNumber.label"));
        houseNumber.setMaxLength(8);
        houseNumber.setRequired(true);
        houseNumber.setId("houseNumberTextField");

        EmailField email = new EmailField();
        email.setLabel(this.getTranslation("view.createStudentProfile.email.label"));
        email.setMaxLength(256);
        email.setRequiredIndicatorVisible(true);
        email.setId("emailTextField");

        TextField telephone = new TextField();
        telephone.setLabel(this.getTranslation("view.createStudentProfile.telephone.label"));
        telephone.setId("telephoneTextField");
        telephone.setMaxLength(32);

        MemoryBuffer buffer = new MemoryBuffer();
        Upload uploadProfilePicture = new Upload(buffer);
        uploadProfilePicture.setDropLabel(new Label(this.getTranslation("view.createStudentProfile.profilePicture.label")));
        uploadProfilePicture.setAcceptedFileTypes("image/jpeg", "image/png", "image/gif", "image/svg+xml");
        uploadProfilePicture.setMaxFileSize(1024 * 1024);
        uploadProfilePicture.addSucceededListener(event -> {
            try {
                if(buffer.getInputStream() != null && buffer.getInputStream().available() > 0) {
                    this.picture = buffer.getInputStream().readAllBytes();
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });
        uploadProfilePicture.setId("uploadProfilePicture");

        MemoryBuffer buffer2 = new MemoryBuffer();
        Upload uploadCV = new Upload(buffer2);
        uploadCV.setDropLabel(new Label(this.getTranslation("view.createStudentProfile.cV.label")));
        uploadCV.setAcceptedFileTypes("application/pdf");
        uploadProfilePicture.setMaxFileSize(3 * 1024 * 1024);
        uploadCV.addSucceededListener(event -> {
            try {
                if(buffer2.getInputStream() != null && buffer2.getInputStream().available() > 0) {
                    this.cV = buffer2.getInputStream().readAllBytes();
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        Button save = new Button();
        save.setText(this.getTranslation("view.createStudentProfile.save.text"));
        save.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        save.addClickListener(event -> {
                    boolean failed = true;
                    try {
                        this.registrationControl.registerStudent(
                                (ProvisionalUserDTO) UI.getCurrent().getSession().getAttribute("provisionalUserDTO"),
                                firstname.getValue(),
                                lastname.getValue(),
                                studyProgramme.getValue(),
                                dateOfBirth.getValue(),
                                matriculationNumber.getValue(),
                                description.getValue(),
                                picture,
                                email.getValue(),
                                telephone.getValue(),
                                street.getValue(),
                                houseNumber.getValue(),
                                zipcode.getValue(),
                                city.getValue(),
                                cV
                        );
                        failed = false;
                        this.navigateToMain();
                    } catch (FirstNameDoesNotMatchRegexException firstNameDoesNotMatchRegexException) {
                        firstname.setErrorMessage(this.getTranslation("view.createStudentProfile.exception.firstName"));
                        firstname.setInvalid(true);
                    } catch (LastNameDoesNotMatchRegexException lastNameDoesNotMatchRegexException) {
                        lastname.setErrorMessage(this.getTranslation("view.createStudentProfile.exception.lastName"));
                        lastname.setInvalid(true);
                    } catch (DegreeProgramDoesNotMatchRegexException degreeProgramDoesNotMatchRegexException) {
                        studyProgramme.setErrorMessage(this.getTranslation("view.createStudentProfile.exception.degreeProgram"));
                        studyProgramme.setInvalid(true);
                    } catch (RegistrationNumberDoesNotMatchRegexException registrationNumberDoesNotMatchRegexException) {
                        matriculationNumber.setErrorMessage(this.getTranslation("view.createStudentProfile.exception.registrationNumber.regex"));
                        matriculationNumber.setInvalid(true);
                    } catch (ZipCodeDoesNotMatchRegexException zipCodeDoesNotMatchRegexException){
                        zipcode.setErrorMessage(this.getTranslation("view.createStudentProfile.exception.zipCode"));
                        zipcode.setInvalid(true);
                    } catch (TownDoesNotMatchRegexException townDoesNotMatchRegexException) {
                        city.setErrorMessage(this.getTranslation("view.createStudentProfile.exception.town"));
                        city.setInvalid(true);
                    } catch (StreetDoesNotMatchRegexException streetDoesNotMatchRegexException) {
                        street.setErrorMessage(this.getTranslation("view.createStudentProfile.exception.street"));
                        street.setInvalid(true);
                    } catch (HouseNumberDoesNotMatchRegexException houseNumberDoesNotMatchRegexException) {
                        houseNumber.setErrorMessage(this.getTranslation("view.createStudentProfile.exception.houseNumber"));
                        houseNumber.setInvalid(true);
                    } catch (EmailDoesNotMatchRegexException emailDoesNotMatchRegexException) {
                        email.setErrorMessage(this.getTranslation("view.createStudentProfile.exception.email"));
                        email.setInvalid(true);
                    } catch (PhoneNumberDoesNotMatchRegexException phoneNumberDoesNotMatchRegexException) {
                        telephone.setErrorMessage(this.getTranslation("view.createStudentProfile.exception.telephone"));
                        telephone.setInvalid(true);
                    } catch (RegistrationNumberAlreadyUsedException registrationNumberAlreadyUsedException) {
                        matriculationNumber.setErrorMessage(this.getTranslation("view.createStudentProfile.exception.registrationNumber.duplicate"));
                        matriculationNumber.setInvalid(true);
                    } catch (DateOfBirthIsNullException dateOfBirthIsNullException) {
                        dateOfBirth.setErrorMessage(this.getTranslation("view.createStudentProfile.exception.dateOfBirth"));
                        dateOfBirth.setInvalid(true);
                    } catch (Exception exception) {
                        firstname.setErrorMessage(this.getTranslation("view.createStudentProfile.exception.default"));
                        firstname.setInvalid(true);
                    } finally {
                        if(failed) {
                            NotificationComponent.createNotificationComponent("Registrieren fehlgeschlagen");
                        }
                    }
        });
        save.setId("saveButton");

        Button cancel = new Button();
        cancel.setText(this.getTranslation("view.createStudentProfile.cancel"));
        cancel.addClickListener(event -> this.navigateToLogin());
        cancel.setId("cancelButton");

        Label space1 = new Label("");
        space1.setHeight("1em");
        Label space2 = new Label("");
        space2.setHeight("1em");
        Label space3 = new Label("");
        space3.setHeight("1em");
        Label space4 = new Label("");
        space4.setHeight("3em");

        FormLayout formLayout = new FormLayout();
        formLayout.add(title, firstname, lastname, studyProgramme, dateOfBirth, matriculationNumber, description, zipcode, city, street, houseNumber, email, telephone, space1, uploadProfilePicture, space2, uploadCV, space3, save, cancel, space4);
        formLayout.setColspan(title, 4);
        formLayout.setColspan(firstname, 4);
        formLayout.setColspan(lastname, 4);
        formLayout.setColspan(studyProgramme, 4);
        formLayout.setColspan(dateOfBirth, 2);
        formLayout.setColspan(matriculationNumber, 2);
        formLayout.setColspan(description, 4);
        formLayout.setColspan(zipcode, 1);
        formLayout.setColspan(city, 3);
        formLayout.setColspan(street, 3);
        formLayout.setColspan(houseNumber, 1);
        formLayout.setColspan(email, 4);
        formLayout.setColspan(telephone, 4);
        formLayout.setColspan(uploadProfilePicture, 4);
        formLayout.setColspan(uploadCV, 4);
        formLayout.setColspan(save, 4);
        formLayout.setColspan(cancel, 4);
        formLayout.setMaxWidth("700px");
        formLayout.getStyle().set("align-self", "center");
        formLayout.setResponsiveSteps(new FormLayout.ResponsiveStep("500px", 4));

        VerticalLayout layout = getContent();
        layout.add(formLayout);
        layout.setAlignItems(FlexComponent.Alignment.CENTER);
        layout.setJustifyContentMode(FlexComponent.JustifyContentMode.CENTER);
    }

    private void navigateToMain() {
        UI.getCurrent().navigate(MainView.class);
    }

    private void navigateToLogin() {
        UI.getCurrent().navigate(LoginView.class);
    }

    @Override
    public void beforeEnter(BeforeEnterEvent beforeEnterEvent) {
        String role =(String) UI.getCurrent().getSession().getAttribute(SessionKeyStrings.USER_ROLE);
        if(role != null){
            beforeEnterEvent.rerouteTo(MainView.class);
        }
        if(UI.getCurrent().getSession().getAttribute("provisionalUserDTO") == null) {
            beforeEnterEvent.rerouteTo(LoginView.class);
        }
    }

    @Override
    public void beforeLeave(BeforeLeaveEvent beforeLeaveEvent) {
        UI.getCurrent().getSession().setAttribute("provisionalUserDTO", null);
    }
}
