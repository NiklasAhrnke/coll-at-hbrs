package de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.student;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.grid.ColumnTextAlign;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.grid.GridVariant;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.FlexComponent.Alignment;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.tabs.*;
import com.vaadin.flow.component.textfield.EmailField;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.upload.Upload;
import com.vaadin.flow.component.upload.receivers.MemoryBuffer;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.component.avatar.Avatar;
import com.vaadin.flow.server.StreamResource;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.textfield.TextField;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.ApplicationControl;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.ProfileControl;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.exception.*;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.ApplicationDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.StudentDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.services.AuthenticationService;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.Roles;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.SessionKeyStrings;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.components.ApplicationDetailsComponent;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.components.MainLayout;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.components.NotificationComponent;

import javax.annotation.security.RolesAllowed;
import java.io.ByteArrayInputStream;
import java.util.Objects;


@Route(value = "alleEinstellungen", layout = MainLayout.class)
@RolesAllowed({Roles.STUDENT})
public class AppStudentView extends Composite<VerticalLayout> {

    private final ProfileControl profileControl;
    private final AuthenticationService authenticationService;
    private final ApplicationControl applicationControl;
    private byte[] picture;
    private byte[] cV;

    public AppStudentView(ProfileControl profileControl, AuthenticationService authenticationService, ApplicationControl applicationControl) {
        this.profileControl = profileControl;
        this.authenticationService = authenticationService;
        this.applicationControl = applicationControl;


        StudentDTO student = (StudentDTO) UI.getCurrent().getSession().getAttribute(SessionKeyStrings.CURRENT_USER);
        var applicationDTOList = applicationControl.getApplicationsOfStudent(student.getStudentId());

        // Tab: Profil
        VerticalLayout profileLayout = new VerticalLayout();
        Avatar avatar = new Avatar();
        byte[] profilePicture = student.getPicture();
        if (profilePicture != null) {
            StreamResource streamResource = new StreamResource("profilePicture", () -> new ByteArrayInputStream(profilePicture));
            avatar.setImageResource(streamResource);
        }
        avatar.setWidth("80px");
        avatar.setHeight("80px");

        MemoryBuffer buffer = new MemoryBuffer();
        Upload uploadProfilePicture = new Upload(buffer);
        uploadProfilePicture.setDropLabel(new Label(this.getTranslation("view.createStudentProfile.profilePicture.label")));
        uploadProfilePicture.setAcceptedFileTypes("image/jpeg", "image/png", "image/gif", "image/svg+xml");
        uploadProfilePicture.setMaxFileSize(1024 * 1024);
        uploadProfilePicture.addSucceededListener(event -> {
            try {
                if (buffer.getInputStream() != null && buffer.getInputStream().available() > 0) {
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
        uploadCV.setMaxFileSize(3 * 1024 * 1024);
        uploadCV.addSucceededListener(event -> {
            try {
                if (buffer2.getInputStream() != null && buffer2.getInputStream().available() > 0) {
                    this.cV = buffer2.getInputStream().readAllBytes();
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        TextField firstname = new TextField();
        firstname.setLabel(this.getTranslation("view.createStudentProfile.firstname.label"));
        firstname.setMaxLength(64);
        firstname.setRequired(true);
        firstname.setReadOnly(true);
        firstname.setValue(student.getFirstName());
        firstname.setId("firstnameTextField");

        TextField lastname = new TextField();
        lastname.setLabel(this.getTranslation("view.createStudentProfile.lastname.label"));
        lastname.setMaxLength(64);
        lastname.setRequired(true);
        lastname.setReadOnly(true);
        lastname.setValue(student.getLastName());
        lastname.setId("lastnameTextField");

        TextField studyProgramme = new TextField();
        studyProgramme.setLabel(this.getTranslation("view.createStudentProfile.studyProgramme.label"));
        studyProgramme.setMaxLength(256);
        studyProgramme.setRequired(true);
        studyProgramme.setReadOnly(true);
        studyProgramme.setValue(student.getDegreeProgram());
        studyProgramme.setId("studyProgrammeTextField");

        DatePicker dateOfBirth = new DatePicker();
        dateOfBirth.setLabel(this.getTranslation("view.createStudentProfile.dateOfBirth.label"));
        dateOfBirth.setRequired(true);
        dateOfBirth.setReadOnly(true);
        dateOfBirth.setValue(student.getDateOfBirth());
        dateOfBirth.setId("dateOfBirthDatePicker");

        TextField matriculationNumber = new TextField();
        matriculationNumber.setLabel(this.getTranslation("view.createStudentProfile.matriculationNumber.label"));
        matriculationNumber.setMaxLength(7);
        matriculationNumber.setRequired(true);
        matriculationNumber.setReadOnly(true);
        matriculationNumber.setValue(student.getRegistrationNumber().toString());
        matriculationNumber.setId("matriculationNumberTextField");

        TextArea description = new TextArea();
        description.setLabel(this.getTranslation("view.createStudentProfile.description.label"));
        description.setMaxLength(4096);
        description.setRequired(false);
        description.setReadOnly(true);
        description.setValue(Objects.requireNonNullElse(student.getDescription(), ""));
        description.setHeight("10em");
        description.setId("descriptionTextArea");

        TextField zipcode = new TextField();
        zipcode.setLabel(this.getTranslation("view.createStudentProfile.zipcode.label"));
        zipcode.setMaxLength(8);
        zipcode.setRequired(true);
        zipcode.setReadOnly(true);
        zipcode.setValue(student.getPostalCode());
        zipcode.setId("zipcodeTextField");

        TextField city = new TextField();
        city.setLabel(this.getTranslation("view.createStudentProfile.city.label"));
        city.setMaxLength(64);
        city.setRequired(true);
        city.setReadOnly(true);
        city.setValue(student.getTown());
        city.setId("cityTextField");

        TextField street = new TextField();
        street.setLabel(this.getTranslation("view.createStudentProfile.street.label"));
        street.setMaxLength(256);
        street.setRequired(true);
        street.setReadOnly(true);
        street.setValue(student.getStreet());
        street.setId("streetTextField");

        TextField houseNumber = new TextField();
        houseNumber.setLabel(this.getTranslation("view.createStudentProfile.houseNumber.label"));
        houseNumber.setMaxLength(8);
        houseNumber.setRequired(true);
        houseNumber.setReadOnly(true);
        houseNumber.setValue(student.getHouseNumber());
        houseNumber.setId("houseNumberTextField");

        EmailField email = new EmailField();
        email.setLabel(this.getTranslation("view.createStudentProfile.email.label"));
        email.setMaxLength(256);
        email.setRequiredIndicatorVisible(true);
        email.setReadOnly(true);
        email.setValue(student.getEmail());
        email.setId("emailTextField");

        TextField telephone = new TextField();
        telephone.setLabel(this.getTranslation("view.createStudentProfile.telephone.label"));
        telephone.setMaxLength(32);
        telephone.setRequired(false);
        telephone.setReadOnly(true);
        telephone.setValue(Objects.requireNonNullElse(student.getPhone_number(), ""));
        telephone.setId("telephoneTextField");

        Icon cVInformationIcon = new Icon(student.getCurriculumVitaeId() == null ? VaadinIcon.CLOSE : VaadinIcon.CHECK);
        cVInformationIcon.setColor(student.getCurriculumVitaeId() == null ? "red" : "green");
        TextField cVInformation = new TextField();
        cVInformation.setLabel("Lebenslauf");
        cVInformation.setRequired(false);
        cVInformation.setReadOnly(true);
        cVInformation.setPrefixComponent(cVInformationIcon);
        cVInformation.setValue(student.getCurriculumVitaeId() == null ? "Kein Lebenslauf hochgeladen" : "Lebenslauf vorhanden");

        FormLayout formLayout = new FormLayout();

        Button buttonEdit = new Button("Profil editieren");
        buttonEdit.setId("buttonEdit");
        buttonEdit.addClickListener(event -> {
            if (buttonEdit.getText().equals("Profil editieren")) {
                firstname.setReadOnly(false);
                lastname.setReadOnly(false);
                studyProgramme.setReadOnly(false);
                dateOfBirth.setReadOnly(false);
                description.setReadOnly(false);
                zipcode.setReadOnly(false);
                city.setReadOnly(false);
                street.setReadOnly(false);
                houseNumber.setReadOnly(false);
                email.setReadOnly(false);
                telephone.setReadOnly(false);

                buttonEdit.setText("Profil speichern");
                profileLayout.replace(avatar, uploadProfilePicture);
                formLayout.remove(cVInformation);
                formLayout.getElement().insertChild(12, uploadCV.getElement());
                return;
            }

            boolean failed = true;

            try {
                this.profileControl.editStudent(
                        student,
                        firstname.getValue(),
                        lastname.getValue(),
                        studyProgramme.getValue(),
                        dateOfBirth.getValue(),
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
                UI.getCurrent().getPage().reload();
            } catch (FirstNameDoesNotMatchRegexException firstNameDoesNotMatchRegexException) {
                firstname.setErrorMessage(this.getTranslation("view.createStudentProfile.exception.firstName"));
                firstname.setInvalid(true);
            } catch (LastNameDoesNotMatchRegexException lastNameDoesNotMatchRegexException) {
                lastname.setErrorMessage(this.getTranslation("view.createStudentProfile.exception.lastName"));
                lastname.setInvalid(true);
            } catch (DegreeProgramDoesNotMatchRegexException degreeProgramDoesNotMatchRegexException) {
                studyProgramme.setErrorMessage(this.getTranslation("view.createStudentProfile.exception.degreeProgram"));
                studyProgramme.setInvalid(true);
            } catch (ZipCodeDoesNotMatchRegexException zipCodeDoesNotMatchRegexException) {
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
            } catch (DateOfBirthIsNullException dateOfBirthIsNullException) {
                dateOfBirth.setErrorMessage(this.getTranslation("view.createStudentProfile.exception.dateOfBirth"));
                dateOfBirth.setInvalid(true);
            } catch (Exception exception) {
                firstname.setErrorMessage(this.getTranslation("view.createStudentProfile.exception.default"));
                firstname.setInvalid(true);
            } finally {
                if (failed) {
                    NotificationComponent.createNotificationComponent("Speichern fehlgeschlagen");
                }
            }
        });

        Button buttonDeactivate = new Button("Profil deaktivieren");
        buttonDeactivate.setId("deactivateButton");
        buttonDeactivate.addThemeVariants(ButtonVariant.LUMO_PRIMARY, ButtonVariant.LUMO_ERROR);
        buttonDeactivate.addClickListener(event -> {
            this.showDeleteAccountPopUp();
        });

        Label space1 = new Label("");
        space1.setHeight("1em");
        Label space2 = new Label("");
        space2.setHeight("1em");

        formLayout.add(firstname, lastname, studyProgramme, dateOfBirth, matriculationNumber, description, zipcode, city, street, houseNumber, email, telephone, cVInformation, space1, buttonEdit, space2, buttonDeactivate);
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
        formLayout.setColspan(cVInformation, 4);
        formLayout.setColspan(uploadCV, 4);
        formLayout.setColspan(buttonEdit, 4);
        formLayout.setColspan(buttonDeactivate, 4);
        formLayout.setMaxWidth("700px");
        formLayout.getStyle().set("align-self", "center");
        formLayout.setResponsiveSteps(new FormLayout.ResponsiveStep("500px", 4));
        profileLayout.add(avatar);
        profileLayout.add(formLayout);
        profileLayout.setAlignItems(Alignment.CENTER);

        /* - - - - - - - - - - - - - - - */

        // Tab: Aktuelle Bewerbungen
        VerticalLayout applicationLayout = new VerticalLayout();
        Grid<ApplicationDTO> applicationGrid = new Grid<>();
        applicationGrid.setSelectionMode(Grid.SelectionMode.NONE);
        applicationGrid.addThemeVariants(GridVariant.LUMO_NO_BORDER);
        applicationGrid.addColumn(applicationDTO -> applicationDTO.getAdvertisement().getTitle()).setHeader("Anzeigentitel").setSortable(true).setTextAlign(ColumnTextAlign.START);

        applicationGrid.addColumn(applicationDTO -> applicationDTO.getAdvertisement().getCompany().getName()).setHeader("Institution").setSortable(true);
        applicationGrid.addColumn(applicationDTO -> applicationDTO.getAdvertisement().getCompany().getEmail()).setHeader("E-Mail").setSortable(true);
        applicationGrid.addColumn(applicationDTO -> {
            var company = applicationDTO.getAdvertisement().getCompany();
            return String.format("%s (%s)", company.getTown(), company.getPostalCode());
        }).setHeader("Standort").setSortable(true);

        applicationGrid.addColumn(applicationDTO -> {
            String creationDate = applicationDTO.getCreationDate().toString();
            return creationDate.substring(8, 10) + "." + creationDate.substring(5, 7) + "." + creationDate.substring(0, 4);
        }).setHeader("Beworben am").setSortable(true);
        applicationGrid.addComponentColumn(applicationDTO -> {
            Button viewButton = new Button("Einsehen");
            viewButton.addClickListener(event -> {
                ApplicationDetailsComponent.createApplicationDetailsComponent(applicationDTO);
            });
            return viewButton;
        }).setTextAlign(ColumnTextAlign.CENTER);
        applicationGrid.setItems(applicationDTOList);

        applicationLayout.setAlignItems(Alignment.CENTER);
        applicationLayout.add(applicationGrid);

        /* - - - - - - - - - - - - - - - */

        TabSheet tabSheet = new TabSheet();
        tabSheet.add("Profil", profileLayout);
        tabSheet.add("Bewerbungen", applicationLayout);
        tabSheet.setSizeFull();
        tabSheet.addThemeVariants(TabSheetVariant.LUMO_TABS_CENTERED);

        VerticalLayout mainLayout = getContent();
        mainLayout.add(tabSheet);
        mainLayout.setSizeFull();
    }

    private void showDeleteAccountPopUp() {
        Dialog dialog = new Dialog();
        VerticalLayout dialogLayout = new VerticalLayout();

        Button buttonDelete = new Button(this.getTranslation("view.deleteProfileFinallyView.delete-finally"));
        buttonDelete.addThemeVariants(ButtonVariant.LUMO_ERROR);
        buttonDelete.setWidthFull();
        buttonDelete.setId("deleteButton"); // Added ID to the delete button
        buttonDelete.addClickListener(event -> {
            try {
                this.profileControl.deprecateUser();
                authenticationService.logout();
                System.out.println("User Status: gelöscht");

            } catch (UserDeprecatedException e) {
                System.out.println("User already deprecated");
            }
        });

        Button buttonCancel = new Button("Abbrechen");
        buttonCancel.addClickListener(event -> {
            dialog.close();
        });
        buttonCancel.setWidthFull();

        dialogLayout.add(buttonDelete, buttonCancel);
        dialog.add(dialogLayout);
        dialog.open();
    }
}