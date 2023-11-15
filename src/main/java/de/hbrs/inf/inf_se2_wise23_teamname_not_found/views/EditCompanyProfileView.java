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
    TextField rating_number = new TextField("Amount of Ratings");
    TextField social_media_facebook = new TextField("Facebook (Meta)");
    TextField social_media_instagram = new TextField("Instagram");
    TextField social_media_linked_in = new TextField("Linked In");
    TextField social_media_tik_tok = new TextField("Tik Tok");
    TextField social_media_x = new TextField("Facebook Link (Meta)");
    TextField social_media_xing = new TextField("Facebook Link (Meta)");
    Button saveButton = new Button("Save");

    private final Binder<CompanyDTO> companyDTOBinder = new Binder<>(CompanyDTO.class);
    public EditCompanyProfileView(ProfileControl profileControl){
        rating_number.setReadOnly(true);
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
        add(name, industry, rating, rating_number, social_media_facebook, social_media_instagram, social_media_x, social_media_xing, social_media_linked_in, social_media_tik_tok, saveButton);
    }
}
