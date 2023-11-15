package de.hbrs.inf.inf_se2_wise23_teamname_not_found.views;

import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.NumberField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.router.Route;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.ProfileControl;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.CompanyDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.User;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.Roles;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.SessionKeyStrings;

import javax.annotation.security.RolesAllowed;

@Route("editCompanyProfile")
@RolesAllowed({Roles.USER, Roles.COMPANY,Roles.STUDENT})
public class EditCompanyProfileView extends VerticalLayout {

    TextField industry = new TextField("Indurstry");
    TextField name = new TextField("Company Name");
    TextField rating = new TextField("Current Rating");
    TextField ratingNumber = new TextField("Amount of Ratings");
    TextField socialMediaFacebook = new TextField("Facebook (Meta)");
    TextField social_media_instagram = new TextField("Instagram");
    TextField socialMediaLinkedIn = new TextField("Linked In");
    TextField socialMediaTikTok = new TextField("Tik Tok");
    TextField socialMediaX = new TextField("Facebook Link (Meta)");
    TextField socialMediaXing = new TextField("Facebook Link (Meta)");
    Button saveButton = new Button("Save");

    private final Binder<CompanyDTO> companyDTOBinder = new Binder<>(CompanyDTO.class);
    public EditCompanyProfileView(ProfileControl profileControl){
        ratingNumber.setReadOnly(true);
        rating.setReadOnly(true);

        saveButton.addClickListener(e -> {
           CompanyDTO companydata = companyDTOBinder.getBean();
           if(companydata.getRating() == null){
               companydata.setRating(0.0d);
           }
           if(companydata.getRatingNumber() == null){
               companydata.setRatingNumber(0);
           }
           System.out.println(companydata.getRating() + " " + companydata.getRatingNumber());
           profileControl.updateProfile(companydata);
        });

        User currentUser = (User) UI.getCurrent().getSession().getAttribute(SessionKeyStrings.CURRENT_USER);
        companyDTOBinder.setBean(profileControl.getCompanyByUser(currentUser));
        companyDTOBinder.bindInstanceFields(this);
        add(name, industry, rating, ratingNumber, socialMediaFacebook, social_media_instagram, socialMediaX, socialMediaXing, socialMediaLinkedIn, socialMediaTikTok, saveButton);
    }
}
