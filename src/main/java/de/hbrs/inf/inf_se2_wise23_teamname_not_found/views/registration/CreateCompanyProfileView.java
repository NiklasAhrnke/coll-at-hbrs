package de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.registration;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.Text;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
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
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.CompanyMainView;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.MainView;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.components.NotificationComponent;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.login.LoginView;

@Route("profile/create/company")
@AnonymousAllowed
public class CreateCompanyProfileView extends Composite<VerticalLayout> implements HasDynamicTitle, BeforeEnterObserver, BeforeLeaveObserver {

    private final RegistrationControl registrationControl;
    private byte[] picture;

    @Override
    public String getPageTitle() {
        return this.getTranslation("view.createCompanyProfile.title");
    }

    public CreateCompanyProfileView(RegistrationControl registrationControl) {
        this.registrationControl = registrationControl;

        H2 title = new H2();
        title.setText(this.getTranslation("view.createCompanyProfile.title"));

        TextField companyName = new TextField();
        companyName.setLabel(this.getTranslation("view.createCompanyProfile.companyName.label"));
        companyName.setMaxLength(256);
        companyName.setRequired(true);
        companyName.setId("companyNameTextField");

        TextField industry = new TextField();
        industry.setLabel(this.getTranslation("view.createCompanyProfile.industry.label"));
        industry.setMaxLength(128);
        industry.setRequired(true);
        industry.setId("industryTextField");

        TextArea description = new TextArea();
        description.setLabel(this.getTranslation("view.createCompanyProfile.description.label"));
        description.setRequired(false);
        description.setMaxLength(4096);
        description.setHeight("10em");
        description.setId("descriptionTextArea");

        TextField zipcode = new TextField();
        zipcode.setLabel(this.getTranslation("view.createCompanyProfile.zipcode.label"));
        zipcode.setMaxLength(8);
        zipcode.setRequired(true);
        zipcode.setId("zipcodeTextField");

        TextField city = new TextField();
        city.setLabel(this.getTranslation("view.createCompanyProfile.city.label"));
        city.setMaxLength(64);
        city.setRequired(true);
        city.setId("cityTextField");

        TextField street = new TextField();
        street.setLabel(this.getTranslation("view.createCompanyProfile.street.label"));
        street.setMaxLength(256);
        street.setRequired(true);
        street.setId("streetTextField");

        TextField houseNumber = new TextField();
        houseNumber.setLabel(this.getTranslation("view.createCompanyProfile.houseNumber.label"));
        houseNumber.setMaxLength(8);
        houseNumber.setRequired(true);
        houseNumber.setId("houseNumberTextField");

        EmailField email = new EmailField();
        email.setLabel(this.getTranslation("view.createCompanyProfile.email.label"));
        email.setMaxLength(256);
        email.setRequiredIndicatorVisible(true);
        email.setId("emailTextField");

        TextField telephone = new TextField();
        telephone.setLabel(this.getTranslation("view.createCompanyProfile.telephone.label"));
        telephone.setMaxLength(32);
        telephone.setRequired(false);
        telephone.setId("telephoneTextField");

        TextField socialMediaLinkedIn = new TextField();
        socialMediaLinkedIn.setLabel(this.getTranslation("view.createCompanyProfile.socialMediaLinkedIn.label"));
        socialMediaLinkedIn.setMaxLength(1024);
        socialMediaLinkedIn.setRequired(false);
        socialMediaLinkedIn.setId("socialMediaLinkedInTextField");

        TextField socialMediaXing = new TextField();
        socialMediaXing.setLabel(this.getTranslation("view.createCompanyProfile.socialMediaXing.label"));
        socialMediaXing.setMaxLength(1024);
        socialMediaXing.setRequired(false);
        socialMediaXing.setId("socialMediaXingTextField");

        TextField socialMediaX = new TextField();
        socialMediaX.setLabel(this.getTranslation("view.createCompanyProfile.socialMediaX.label"));
        socialMediaX.setMaxLength(1024);
        socialMediaX.setRequired(false);
        socialMediaX.setId("socialMediaXTextField");

        TextField socialMediaInstagram = new TextField();
        socialMediaInstagram.setLabel(this.getTranslation("view.createCompanyProfile.socialMediaInstagram.label"));
        socialMediaInstagram.setMaxLength(1024);
        socialMediaInstagram.setRequired(false);
        socialMediaInstagram.setId("socialMediaInstagramTextField");

        TextField socialMediaFacebook = new TextField();
        socialMediaFacebook.setLabel(this.getTranslation("view.createCompanyProfile.socialMediaFacebook.label"));
        socialMediaFacebook.setMaxLength(1024);
        socialMediaFacebook.setRequired(false);
        socialMediaFacebook.setId("socialMediaFacebookTextField");

        TextField socialMediaTikTok = new TextField();
        socialMediaTikTok.setLabel(this.getTranslation("view.createCompanyProfile.socialMediaTikTok.label"));
        socialMediaTikTok.setMaxLength(1024);
        socialMediaTikTok.setRequired(false);
        socialMediaTikTok.setId("socialMediaTikTokTextField");

        MemoryBuffer buffer = new MemoryBuffer();
        Upload uploadProfilePicture = new Upload(buffer);
        uploadProfilePicture.setDropLabel(new Label(this.getTranslation("view.createCompanyProfile.profilePicture.label")));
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

        Button save = new Button();
        save.setText(this.getTranslation("view.createCompanyProfile.save.text"));
        save.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        save.addClickListener(event -> {
            boolean failed = true;
            try {
                this.registrationControl.registerCompany(
                        (ProvisionalUserDTO) UI.getCurrent().getSession().getAttribute("provisionalUserDTO"),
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
                this.navigateToMain();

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
                    NotificationComponent.createNotificationComponent("Registrieren fehlgeschlagen");
                }
            }
        });
        save.setId("saveButton");

        Button cancel = new Button();
        cancel.setText(this.getTranslation("view.register.cancel"));
        cancel.addClickListener(event -> this.navigateToLogin());
        cancel.setId("cancelButton");

        Label space1 = new Label("");
        space1.setHeight("1em");
        Label space2 = new Label("");
        space2.setHeight("1em");
        Label space3 = new Label("");
        space3.setHeight("3em");

        FormLayout formlayout = new FormLayout();
        formlayout.add(title, companyName, industry, description, zipcode, city, street, houseNumber, email, telephone, socialMediaLinkedIn, socialMediaXing, socialMediaX, socialMediaInstagram, socialMediaFacebook, socialMediaTikTok, space1, uploadProfilePicture, space2, save, cancel, space3);
        formlayout.setColspan(title, 4);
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
        formlayout.setColspan(save, 4);
        formlayout.setColspan(cancel, 4);
        formlayout.setMaxWidth("700px");
        formlayout.getStyle().set("align-self", "center");
        formlayout.setResponsiveSteps(new FormLayout.ResponsiveStep("500px", 4));

        VerticalLayout layout = getContent();
        layout.add(formlayout);
        layout.setAlignItems(FlexComponent.Alignment.CENTER);
        layout.setJustifyContentMode(FlexComponent.JustifyContentMode.CENTER);
    }

    private void navigateToMain() {
        UI.getCurrent().navigate(CompanyMainView.class);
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
