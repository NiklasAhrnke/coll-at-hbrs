package de.hbrs.inf.inf_se2_wise23_teamname_not_found.views;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.Text;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.BeforeEnterObserver;
import com.vaadin.flow.router.HasDynamicTitle;
import com.vaadin.flow.router.Route;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.Roles;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.SessionKeyStrings;

import javax.annotation.security.RolesAllowed;

@Route("editProfile")
@RolesAllowed({Roles.COMPANY,Roles.STUDENT})
public class EditProfileView extends Composite<VerticalLayout> implements HasDynamicTitle, BeforeEnterObserver {

    @Override
    public String getPageTitle() {
        return this.getTranslation("view.editProfileView.title");
    }

    public EditProfileView() {
       Text text = new Text(this.getTranslation("view.editProfileView.error"));
       text.setId("errorText"); // Added ID to the text
       this.getContent().add(text);
    }

    @Override
    public void beforeEnter(BeforeEnterEvent beforeEnterEvent) {
        String role =(String) UI.getCurrent().getSession().getAttribute(SessionKeyStrings.USER_ROLE);
        if(role.equals(Roles.STUDENT)){
            beforeEnterEvent.rerouteTo(EditStudentProfileView.class);
        }
        if(role.equals(Roles.COMPANY)){
            beforeEnterEvent.rerouteTo(EditCompanyProfileView.class);
        }

    }
}