package de.hbrs.inf.inf_se2_wise23_teamname_not_found.views;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.router.HasDynamicTitle;
import com.vaadin.flow.router.Route;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.ProfileControl;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.CompanyDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.Roles;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.SessionKeyStrings;

import javax.annotation.security.RolesAllowed;

@Route("editCompanyProfile")
@RolesAllowed({Roles.COMPANY})
public class EditCompanyProfileView extends Composite<VerticalLayout> implements HasDynamicTitle {

    TextField industry = new TextField(this.getTranslation("view.editCompanyProfileView.industry"));
    TextField name = new TextField(this.getTranslation("view.editCompanyProfileView.company-name"));
    TextField rating = new TextField(this.getTranslation("view.editCompanyProfileView.current-rating"));
    TextField ratingNumber = new TextField(this.getTranslation("view.editCompanyProfileView.rating-number"));
    TextField socialMediaFacebook = new TextField(this.getTranslation("view.editCompanyProfileView.facebook"));
    TextField social_media_instagram = new TextField(this.getTranslation("view.editCompanyProfileView.instagram"));
    TextField socialMediaLinkedIn = new TextField(this.getTranslation("view.editCompanyProfileView.linked-in"));
    TextField socialMediaTikTok = new TextField(this.getTranslation("view.editCompanyProfileView.tiktok"));
    TextField socialMediaX = new TextField(this.getTranslation("view.editCompanyProfileView.social-x"));
    TextField socialMediaXing = new TextField(this.getTranslation("view.editCompanyProfileView.xing"));
    Button saveButton = new Button(this.getTranslation("view.editCompanyProfileView.form.save"));

    private final Binder<CompanyDTO> companyDTOBinder = new Binder<>(CompanyDTO.class);

    private final ProfileControl profileControl;

    @Override
    public String getPageTitle() {
        return this.getTranslation("view.editCompanyProfileView.title");
    }

    public EditCompanyProfileView(ProfileControl profileControl) {
        this.profileControl = profileControl;

        ratingNumber.setReadOnly(true);
        rating.setReadOnly(true);

        saveButton.addClickListener(e -> {
           CompanyDTO companyData = this.companyDTOBinder.getBean();
           if(companyData.getRating() == null){
               companyData.setRating(0.0d);
           }
           if(companyData.getRatingNumber() == null){
               companyData.setRatingNumber(0);
           }
           this.profileControl.updateProfile(companyData);
        });

        CompanyDTO currentUser = (CompanyDTO) UI.getCurrent().getSession().getAttribute(SessionKeyStrings.CURRENT_USER);
        this.companyDTOBinder.setBean(currentUser);
        this.companyDTOBinder.bindInstanceFields(this);

        setIds();

        this.getContent().add(name, industry, rating, ratingNumber, socialMediaFacebook, social_media_instagram, socialMediaX, socialMediaXing, socialMediaLinkedIn, socialMediaTikTok, saveButton);
    }

    private void setIds() {
        name.setId("nameTextField");
        industry.setId("industryTextField");
        rating.setId("ratingTextField");
        ratingNumber.setId("ratingNumberTextField");
        socialMediaFacebook.setId("socialMediaFacebookTextField");
        social_media_instagram.setId("socialMediaInstagramTextField");
        socialMediaLinkedIn.setId("socialMediaLinkedInTextField");
        socialMediaTikTok.setId("socialMediaTikTokTextField");
        socialMediaX.setId("socialMediaXTextField");
        socialMediaXing.setId("socialMediaXingTextField");
        saveButton.setId("saveButton");
    }
}