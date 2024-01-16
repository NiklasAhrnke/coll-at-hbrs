package de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.company;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.Text;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.avatar.Avatar;
import com.vaadin.flow.component.avatar.AvatarVariant;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.grid.ColumnTextAlign;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.grid.GridVariant;
import com.vaadin.flow.component.grid.dataview.GridListDataView;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.tabs.TabSheet;
import com.vaadin.flow.component.tabs.TabSheetVariant;
import com.vaadin.flow.component.textfield.EmailField;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.component.upload.Upload;
import com.vaadin.flow.component.upload.receivers.MemoryBuffer;
import com.vaadin.flow.data.provider.DataView;
import com.vaadin.flow.data.value.ValueChangeMode;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.server.StreamResource;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.ApplicationControl;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.ProfileControl;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.exception.*;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.AdvertisementDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.ApplicationDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.CompanyDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.StudentDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.Student;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.ApplicationRepository;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.services.AuthenticationService;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.Roles;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.SessionKeyStrings;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.components.ApplicationDetailsComponent;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.components.MainLayout;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.components.NotificationComponent;

import javax.annotation.security.RolesAllowed;
import java.io.ByteArrayInputStream;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Route(value = "company", layout = MainLayout.class)
@RolesAllowed({Roles.COMPANY})
public class AppCompanyView extends Composite<VerticalLayout> {

    private final ProfileControl profileControl;
    private final ApplicationControl applicationControl;
    private final AuthenticationService authenticationService;
    private byte[] picture;

    public AppCompanyView(ProfileControl profileControl, AuthenticationService authenticationService, ApplicationControl applicationControl) {
        this.profileControl = profileControl;
        this.authenticationService = authenticationService;
        this.applicationControl = applicationControl;

        CompanyDTO company = (CompanyDTO) UI.getCurrent().getSession().getAttribute(SessionKeyStrings.CURRENT_USER);
        List<ApplicationDTO> applicationDTOList = new ArrayList<>();
        try {
            applicationDTOList = this.applicationControl.getApplicationsOfCompany(company.getCompanyID());
        } catch(Exception e) {
            e.printStackTrace();
        }

        // Tab: Profil
        VerticalLayout profileLayout = new VerticalLayout();
        Avatar avatar = new Avatar();
        byte[] profilePicture = company.getPicture();
        if(profilePicture != null) {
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
                if(buffer.getInputStream() != null && buffer.getInputStream().available() > 0) {
                    this.picture = buffer.getInputStream().readAllBytes();
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });
        uploadProfilePicture.setId("uploadProfilePicture");

        TextField companyName = new TextField();
        companyName.setLabel(this.getTranslation("view.createCompanyProfile.companyName.label"));
        companyName.setMaxLength(256);
        companyName.setRequired(true);
        companyName.setReadOnly(true);
        companyName.setValue(company.getName());
        companyName.setId("companyNameTextField");

        TextField industry = new TextField();
        industry.setLabel(this.getTranslation("view.createCompanyProfile.industry.label"));
        industry.setMaxLength(128);
        industry.setRequired(true);
        industry.setReadOnly(true);
        industry.setValue(company.getIndustry());
        industry.setId("industryTextField");

        TextArea description = new TextArea();
        description.setLabel(this.getTranslation("view.createCompanyProfile.description.label"));
        description.setRequired(false);
        description.setReadOnly(true);
        description.setValue(Objects.requireNonNullElse(company.getDescription(), ""));
        description.setMaxLength(4096);
        description.setHeight("10em");
        description.setId("descriptionTextArea");

        TextField zipcode = new TextField();
        zipcode.setLabel(this.getTranslation("view.createCompanyProfile.zipcode.label"));
        zipcode.setMaxLength(8);
        zipcode.setRequired(true);
        zipcode.setReadOnly(true);
        zipcode.setValue(company.getPostalCode());
        zipcode.setId("zipcodeTextField");

        TextField city = new TextField();
        city.setLabel(this.getTranslation("view.createCompanyProfile.city.label"));
        city.setMaxLength(64);
        city.setRequired(true);
        city.setReadOnly(true);
        city.setValue(company.getTown());
        city.setId("cityTextField");

        TextField street = new TextField();
        street.setLabel(this.getTranslation("view.createCompanyProfile.street.label"));
        street.setMaxLength(256);
        street.setRequired(true);
        street.setReadOnly(true);
        street.setValue(company.getStreet());
        street.setId("streetTextField");

        TextField houseNumber = new TextField();
        houseNumber.setLabel(this.getTranslation("view.createCompanyProfile.houseNumber.label"));
        houseNumber.setMaxLength(8);
        houseNumber.setRequired(true);
        houseNumber.setReadOnly(true);
        houseNumber.setValue(company.getHouseNumber());
        houseNumber.setId("houseNumberTextField");

        EmailField email = new EmailField();
        email.setLabel(this.getTranslation("view.createCompanyProfile.email.label"));
        email.setMaxLength(256);
        email.setRequiredIndicatorVisible(true);
        email.setReadOnly(true);
        email.setValue(company.getEmail());
        email.setId("emailTextField");

        TextField telephone = new TextField();
        telephone.setLabel(this.getTranslation("view.createCompanyProfile.telephone.label"));
        telephone.setMaxLength(32);
        telephone.setRequired(false);
        telephone.setReadOnly(true);
        telephone.setValue(Objects.requireNonNullElse(company.getPhone_number(), ""));
        telephone.setId("telephoneTextField");

        TextField socialMediaLinkedIn = new TextField();
        socialMediaLinkedIn.setLabel(this.getTranslation("view.createCompanyProfile.socialMediaLinkedIn.label"));
        socialMediaLinkedIn.setMaxLength(1024);
        socialMediaLinkedIn.setRequired(false);
        socialMediaLinkedIn.setReadOnly(true);
        socialMediaLinkedIn.setValue(Objects.requireNonNullElse(company.getSocialMediaLinkedIn(), ""));
        socialMediaLinkedIn.setId("socialMediaLinkedInTextField");

        TextField socialMediaXing = new TextField();
        socialMediaXing.setLabel(this.getTranslation("view.createCompanyProfile.socialMediaXing.label"));
        socialMediaXing.setMaxLength(1024);
        socialMediaXing.setRequired(false);
        socialMediaXing.setReadOnly(true);
        socialMediaXing.setValue(Objects.requireNonNullElse(company.getSocialMediaXing(), ""));
        socialMediaXing.setId("socialMediaXingTextField");

        TextField socialMediaX = new TextField();
        socialMediaX.setLabel(this.getTranslation("view.createCompanyProfile.socialMediaX.label"));
        socialMediaX.setMaxLength(1024);
        socialMediaX.setRequired(false);
        socialMediaX.setReadOnly(true);
        socialMediaX.setValue(Objects.requireNonNullElse(company.getSocialMediaX(), ""));
        socialMediaX.setId("socialMediaXTextField");

        TextField socialMediaInstagram = new TextField();
        socialMediaInstagram.setLabel(this.getTranslation("view.createCompanyProfile.socialMediaInstagram.label"));
        socialMediaInstagram.setMaxLength(1024);
        socialMediaInstagram.setRequired(false);
        socialMediaInstagram.setReadOnly(true);
        socialMediaInstagram.setValue(Objects.requireNonNullElse(company.getSocialMediaInstagram(), ""));
        socialMediaInstagram.setId("socialMediaInstagramTextField");

        TextField socialMediaFacebook = new TextField();
        socialMediaFacebook.setLabel(this.getTranslation("view.createCompanyProfile.socialMediaFacebook.label"));
        socialMediaFacebook.setMaxLength(1024);
        socialMediaFacebook.setRequired(false);
        socialMediaFacebook.setReadOnly(true);
        socialMediaFacebook.setValue(Objects.requireNonNullElse(company.getSocialMediaFacebook(), ""));
        socialMediaFacebook.setId("socialMediaFacebookTextField");

        TextField socialMediaTikTok = new TextField();
        socialMediaTikTok.setLabel(this.getTranslation("view.createCompanyProfile.socialMediaTikTok.label"));
        socialMediaTikTok.setMaxLength(1024);
        socialMediaTikTok.setRequired(false);
        socialMediaTikTok.setReadOnly(true);
        socialMediaTikTok.setValue(Objects.requireNonNullElse(company.getSocialMediaTikTok(), ""));
        socialMediaTikTok.setId("socialMediaTikTokTextField");

        Button buttonEdit = new Button("Profil editieren");
        buttonEdit.setId("buttonEdit");
        buttonEdit.addClickListener(event -> {
            if(buttonEdit.getText().equals("Profil editieren")) {
                companyName.setReadOnly(false);
                industry.setReadOnly(false);
                description.setReadOnly(false);
                zipcode.setReadOnly(false);
                city.setReadOnly(false);
                street.setReadOnly(false);
                houseNumber.setReadOnly(false);
                email.setReadOnly(false);
                telephone.setReadOnly(false);
                socialMediaLinkedIn.setReadOnly(false);
                socialMediaXing.setReadOnly(false);
                socialMediaX.setReadOnly(false);
                socialMediaInstagram.setReadOnly(false);
                socialMediaFacebook.setReadOnly(false);
                socialMediaTikTok.setReadOnly(false);

                buttonEdit.setText("Profil speichern");
                profileLayout.remove(avatar);
                profileLayout.addComponentAsFirst(uploadProfilePicture);
                return;
            }

            boolean failed = true;

            try {
                this.profileControl.editCompany(
                        company,
                        companyName.getValue(),
                        industry.getValue(),
                        description.getValue(),
                        zipcode.getValue(),
                        city.getValue(),
                        street.getValue(),
                        houseNumber.getValue(),
                        email.getValue(),
                        telephone.getValue(),
                        socialMediaLinkedIn.getValue(),
                        socialMediaXing.getValue(),
                        socialMediaX.getValue(),
                        socialMediaInstagram.getValue(),
                        socialMediaFacebook.getValue(),
                        socialMediaTikTok.getValue(),
                        picture
                );
                failed = false;
                UI.getCurrent().getPage().reload();
            } catch (CompanyDoesNotMatchRegexException companyDoesNotMatchRegexException) {
                companyName.setErrorMessage(this.getTranslation("view.createCompanyProfile.exception.companyName"));
                companyName.setInvalid(true);
            } catch (IndustryDoesNotMatchRegexException industryDoesNotMatchRegexException) {
                industry.setErrorMessage(this.getTranslation("view.createCompanyProfile.exception.industry"));
                industry.setInvalid(true);
            } catch (ZipCodeDoesNotMatchRegexException zipCodeDoesNotMatchRegexException) {
                zipcode.setErrorMessage(this.getTranslation("view.createCompanyProfile.exception.zipCode"));
                zipcode.setInvalid(true);
            } catch (TownDoesNotMatchRegexException townDoesNotMatchRegexException) {
                city.setErrorMessage(this.getTranslation("view.createCompanyProfile.exception.town"));
                city.setInvalid(true);
            } catch (StreetDoesNotMatchRegexException streetDoesNotMatchRegexException) {
                street.setErrorMessage(this.getTranslation("view.createCompanyProfile.exception.street"));
                street.setInvalid(true);
            } catch (HouseNumberDoesNotMatchRegexException houseNumberDoesNotMatchRegexException) {
                houseNumber.setErrorMessage(this.getTranslation("view.createCompanyProfile.exception.houseNumber"));
                houseNumber.setInvalid(true);
            } catch (EmailDoesNotMatchRegexException emailDoesNotMatchRegexException) {
                email.setErrorMessage(this.getTranslation("view.createCompanyProfile.exception.email"));
                email.setInvalid(true);
            } catch (PhoneNumberDoesNotMatchRegexException phoneNumberDoesNotMatchRegexException) {
                telephone.setErrorMessage(this.getTranslation("view.createCompanyProfile.exception.telephone"));
                telephone.setInvalid(true);
            } catch (Exception exception) {
                companyName.setErrorMessage(this.getTranslation("view.createCompanyProfile.exception.default"));
                companyName.setInvalid(true);
            } finally {
                if(failed) {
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

        FormLayout formlayout = new FormLayout();
        formlayout.add(companyName, industry, description, zipcode, city, street, houseNumber, email, telephone, socialMediaLinkedIn, socialMediaXing, socialMediaX, socialMediaInstagram, socialMediaFacebook, socialMediaTikTok, space1, buttonEdit, space2, buttonDeactivate);
        formlayout.setColspan(companyName, 2);
        formlayout.setColspan(industry, 2);
        formlayout.setColspan(description, 4);
        formlayout.setColspan(zipcode, 1);
        formlayout.setColspan(city, 3);
        formlayout.setColspan(street, 3);
        formlayout.setColspan(houseNumber, 1);
        formlayout.setColspan(email, 4);
        formlayout.setColspan(telephone, 4);
        formlayout.setColspan(uploadProfilePicture, 4);
        formlayout.setColspan(socialMediaLinkedIn, 4);
        formlayout.setColspan(socialMediaXing, 4);
        formlayout.setColspan(socialMediaX, 4);
        formlayout.setColspan(socialMediaInstagram, 4);
        formlayout.setColspan(socialMediaFacebook, 4);
        formlayout.setColspan(socialMediaTikTok, 4);
        formlayout.setColspan(buttonEdit, 4);
        formlayout.setColspan(buttonDeactivate, 4);
        formlayout.setMaxWidth("700px");
        formlayout.getStyle().set("align-self", "center");
        formlayout.setResponsiveSteps(new FormLayout.ResponsiveStep("500px", 4));
        profileLayout.add(avatar);
        profileLayout.add(formlayout);
        profileLayout.setAlignItems(FlexComponent.Alignment.CENTER);

        /* - - - - - - - - - - - - - - - */

        // Tab: Bewerbungen
        VerticalLayout applicationLayout = new VerticalLayout();
        Grid<ApplicationDTO> applicationGrid = new Grid<>();
        applicationGrid.setSelectionMode(Grid.SelectionMode.NONE);
        applicationGrid.addThemeVariants(GridVariant.LUMO_NO_BORDER);
        applicationGrid.addColumn(applicationDTO -> applicationDTO.getAdvertisement().getTitle()).setHeader("Anzeigentitel").setSortable(true).setTextAlign(ColumnTextAlign.START);
        applicationGrid.addColumn(applicationDTO -> applicationDTO.getStudent().getLastName() + ", " + applicationDTO.getStudent().getFirstName()).setHeader("Bewerber").setSortable(true);
        applicationGrid.addColumn(applicationDTO -> applicationDTO.getStudent().getEmail()).setHeader("Email-Adresse").setSortable(true);
        applicationGrid.addColumn(applicationDTO -> {
            String creationDate = applicationDTO.getCreationDate().toString();
            return creationDate.substring(8,10) + "." + creationDate.substring(5,7) + "." + creationDate.substring(0,4);
        }).setHeader("Eingangsdatum").setSortable(true);
        applicationGrid.addComponentColumn(applicationDTO -> {
            Button viewButton = new Button("Einsehen");
            viewButton.addClickListener(event -> {
                ApplicationDetailsComponent.createApplicationDetailsComponent(applicationDTO);
            });
            return viewButton;
        }).setTextAlign(ColumnTextAlign.CENTER);
        GridListDataView<ApplicationDTO> applicationDataView = applicationGrid.setItems(applicationDTOList);



        TextField applicationSearch = new TextField();
        applicationSearch.setWidth("50%");
        applicationSearch.setPlaceholder("Suche");
        applicationSearch.setPrefixComponent(new Icon(VaadinIcon.SEARCH));
        applicationSearch.setValueChangeMode(ValueChangeMode.LAZY);
        applicationSearch.addValueChangeListener(e -> applicationDataView.refreshAll());
        applicationDataView.addFilter(applicationDTO -> {
            String searchTerm = applicationSearch.getValue();
            if(searchTerm.isEmpty()) {
                return true;
            }
            String date = applicationDTO.getCreationDate().toString();

            boolean matchesTitle = applicationDTO.getAdvertisement().getTitle().contains(searchTerm);
            boolean matchesApplicant = (applicationDTO.getStudent().getLastName() + ", " + applicationDTO.getStudent().getFirstName()).contains(searchTerm);
            boolean matchesMail = applicationDTO.getStudent().getEmail().contains(searchTerm);
            boolean matchesDate = (date.substring(8,10) + "." + date.substring(5,7) + "." + date.substring(0,4)).contains(searchTerm);
            return matchesTitle || matchesApplicant || matchesMail || matchesDate;
        });

        applicationLayout.add(applicationSearch, applicationGrid);

        /* - - - - - - - - - - - - - - - */

        TabSheet tabSheet = new TabSheet();
        tabSheet.add("Profil", profileLayout);
        tabSheet.add("Eingegangene Bewerbungen", applicationLayout);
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
        buttonDelete.addClickListener( event -> {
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
