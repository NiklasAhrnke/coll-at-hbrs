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
import com.vaadin.flow.router.HasDynamicTitle;
import com.vaadin.flow.router.Route;

import com.vaadin.flow.server.auth.AnonymousAllowed;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.Roles;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.ProfileControl;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.exception.ProfileAlreadyExists;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.User;
import org.springframework.beans.factory.annotation.Autowired;

import javax.annotation.security.RolesAllowed;

@Route("profile/create/company")
@RolesAllowed({Roles.CREATE_PROFILE})
@AnonymousAllowed
public class CreateCompanyProfile extends Composite<VerticalLayout> implements HasDynamicTitle {

    @Autowired
    private ProfileControl control;

    @Override
    public String getPageTitle() {
        return this.getTranslation("view.createCompanyProfile.title");
    }

    public CreateCompanyProfile() {
        H2 title = new H2();
        title.setText(this.getTranslation("view.createCompanyProfile.title"));

        TextField companyName = new TextField();
        companyName.setLabel(this.getTranslation("view.createCompanyProfile.companyName.label"));
        companyName.setRequired(true);

        TextField industry = new TextField();
        industry.setLabel(this.getTranslation("view.createCompanyProfile.industry.label"));
        industry.setRequired(true);

        TextArea description = new TextArea();
        description.setLabel(this.getTranslation("view.createCompanyProfile.description.label"));
        description.setRequired(true);

        TextField zipcode = new TextField();
        zipcode.setLabel(this.getTranslation("view.createCompanyProfile.zipcode.label"));
        zipcode.setRequired(true);

        TextField city = new TextField();
        city.setLabel(this.getTranslation("view.createCompanyProfile.city.label"));
        city.setRequired(true);

        TextField street = new TextField();
        street.setLabel(this.getTranslation("view.createCompanyProfile.street.label"));
        street.setRequired(true);

        TextField houseNumber = new TextField();
        houseNumber.setLabel(this.getTranslation("view.createCompanyProfile.houseNumber.label"));
        houseNumber.setRequired(true);

        EmailField email = new EmailField();
        email.setLabel(this.getTranslation("view.createCompanyProfile.email.label"));
        email.setRequiredIndicatorVisible(true);

        TextField telephone = new TextField();
        telephone.setLabel(this.getTranslation("view.createCompanyProfile.telephone.label"));
        telephone.setRequired(true);

        MemoryBuffer buffer = new MemoryBuffer();
        Upload uploadProfilePicture = new Upload(buffer);
        uploadProfilePicture.setAcceptedFileTypes("image/jpeg", "image/png", "image/gif", "image/svg+xml");
        uploadProfilePicture.addSucceededListener(event -> {
            //TODO
        });

        Button save = new Button();
        save.setText(this.getTranslation("view.createCompanyProfile.save.text"));
        save.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        save.addClickListener(event -> {
            try {
                this.control.createCompanyProfile(this.getCurrentUser());
                this.navigateToMain();

            } catch (ProfileAlreadyExists ex) {
                this.navigateToLogin();
            }
        });

        Label space1 = new Label("");
        space1.setHeight("1em");
        Label space2 = new Label("");
        space2.setHeight("1em");

        FormLayout formlayout = new FormLayout();
        formlayout.add(title, companyName, industry, description, zipcode, city, street, houseNumber, email, telephone, space1, uploadProfilePicture, space2, save);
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
        formlayout.setColspan(save, 4);
        formlayout.setMaxWidth("700px");
        formlayout.getStyle().set("align-self", "center");
        formlayout.setResponsiveSteps(
                // Use four columns, if the layout's width exceeds 500px
                new FormLayout.ResponsiveStep("500px", 4));


        VerticalLayout layout = getContent();
        layout.add(formlayout);
        layout.setSizeFull();
        layout.setAlignItems(FlexComponent.Alignment.CENTER);
        layout.setJustifyContentMode(FlexComponent.JustifyContentMode.CENTER);
    }

    private User getCurrentUser() {
        return (User) UI.getCurrent().getSession().getAttribute("current_user");
    }

    private void navigateToMain() {
        UI.getCurrent().navigate(MainView.class);
    }

    private void navigateToLogin() {
        UI.getCurrent().navigate(LoginView.class);
    }
}
