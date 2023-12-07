package de.hbrs.inf.inf_se2_wise23_teamname_not_found.views;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.EmailField;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.component.upload.Upload;
import com.vaadin.flow.component.upload.receivers.MemoryBuffer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.BeforeEnterObserver;
import com.vaadin.flow.router.HasDynamicTitle;
import com.vaadin.flow.router.Route;

import com.vaadin.flow.server.auth.AnonymousAllowed;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.RegistrationControl;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.CompanyDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.ProvisionalUserDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.Roles;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.SessionKeyStrings;
import org.apache.commons.io.IOUtils;

import javax.annotation.security.RolesAllowed;

@Route("profile/create/company")
@RolesAllowed({Roles.CREATE_PROFILE})
@AnonymousAllowed
public class CreateCompanyProfileView extends Composite<VerticalLayout> implements HasDynamicTitle, BeforeEnterObserver {

    private final RegistrationControl registrationControl;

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
        companyName.setRequired(true);
        companyName.setId("companyNameTextField");

        TextField industry = new TextField();
        industry.setLabel(this.getTranslation("view.createCompanyProfile.industry.label"));
        industry.setRequired(true);
        industry.setId("industryTextField");

        TextArea description = new TextArea();
        description.setLabel(this.getTranslation("view.createCompanyProfile.description.label"));
        description.setRequired(true);
        description.setId("descriptionTextArea");

        TextField zipcode = new TextField();
        zipcode.setLabel(this.getTranslation("view.createCompanyProfile.zipcode.label"));
        zipcode.setRequired(true);
        zipcode.setId("zipcodeTextField");

        TextField city = new TextField();
        city.setLabel(this.getTranslation("view.createCompanyProfile.city.label"));
        city.setRequired(true);
        city.setId("cityTextField");

        TextField street = new TextField();
        street.setLabel(this.getTranslation("view.createCompanyProfile.street.label"));
        street.setRequired(true);
        street.setId("streetTextField");

        TextField houseNumber = new TextField();
        houseNumber.setLabel(this.getTranslation("view.createCompanyProfile.houseNumber.label"));
        houseNumber.setRequired(true);
        houseNumber.setId("houseNumberTextField");

        EmailField email = new EmailField();
        email.setLabel(this.getTranslation("view.createCompanyProfile.email.label"));
        email.setRequiredIndicatorVisible(true);
        email.setId("emailTextField");

        TextField telephone = new TextField();
        telephone.setLabel(this.getTranslation("view.createCompanyProfile.telephone.label"));
        telephone.setRequired(false);
        telephone.setId("telephoneTextField");

        TextField socialMediaLinkedIn = new TextField();
        socialMediaLinkedIn.setLabel(this.getTranslation("view.createCompanyProfile.socialMediaLinkedIn.label"));
        socialMediaLinkedIn.setRequired(false);
        socialMediaLinkedIn.setId("socialMediaLinkedInTextField");

        TextField socialMediaXing = new TextField();
        socialMediaXing.setLabel(this.getTranslation("view.createCompanyProfile.socialMediaXing.label"));
        socialMediaXing.setRequired(false);
        socialMediaXing.setId("socialMediaXingTextField");

        TextField socialMediaX = new TextField();
        socialMediaX.setLabel(this.getTranslation("view.createCompanyProfile.socialMediaX.label"));
        socialMediaX.setRequired(false);
        socialMediaX.setId("socialMediaXTextField");

        TextField socialMediaInstagram = new TextField();
        socialMediaInstagram.setLabel(this.getTranslation("view.createCompanyProfile.socialMediaInstagram.label"));
        socialMediaInstagram.setRequired(false);
        socialMediaInstagram.setId("socialMediaInstagramTextField");

        TextField socialMediaFacebook = new TextField();
        socialMediaFacebook.setLabel(this.getTranslation("view.createCompanyProfile.socialMediaFacebook.label"));
        socialMediaFacebook.setRequired(false);
        socialMediaFacebook.setId("socialMediaFacebookTextField");

        TextField socialMediaTikTok = new TextField();
        socialMediaTikTok.setLabel(this.getTranslation("view.createCompanyProfile.socialMediaTikTok.label"));
        socialMediaTikTok.setRequired(false);
        socialMediaTikTok.setId("socialMediaTikTokTextField");

        MemoryBuffer buffer = new MemoryBuffer();
        Upload uploadProfilePicture = new Upload(buffer);
        uploadProfilePicture.setAcceptedFileTypes("image/jpeg", "image/png", "image/gif", "image/svg+xml");
/*        uploadProfilePicture.addSucceededListener(event -> {
            //TODO
        });*/
        uploadProfilePicture.setId("uploadProfilePicture");

        Button save = new Button();
        save.setText(this.getTranslation("view.createCompanyProfile.save.text"));
        save.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        save.addClickListener(event -> {
            try {
                CompanyDTO companyDTO = this.registrationControl.registerCompany(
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
                        IOUtils.toByteArray(buffer.getInputStream())
                );
                this.navigateToMain();
            } catch (Exception e) {
                this.navigateToLogin();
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

        FormLayout formlayout = new FormLayout();
        formlayout.add(title, companyName, industry, description, zipcode, city, street, houseNumber, email, telephone, socialMediaLinkedIn, socialMediaXing, socialMediaX, socialMediaInstagram, socialMediaFacebook, socialMediaTikTok, space1, uploadProfilePicture, space2, save, cancel);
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
    }
}
