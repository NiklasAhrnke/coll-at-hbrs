package de.hbrs.inf.inf_se2_wise23_teamname_not_found.views;

import com.vaadin.flow.component.Text;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.router.Route;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.ProfileControl;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.StudentDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.Student;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.Roles;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.SessionKeyStrings;

import javax.annotation.security.RolesAllowed;

@Route("editProfile")
@RolesAllowed({Roles.USER, Roles.COMPANY,Roles.STUDENT})
public class EditProfileView extends VerticalLayout {


    public EditProfileView(ProfileControl profileControl) {

       String role =(String) UI.getCurrent().getSession().getAttribute(SessionKeyStrings.USER_ROLE);

       if(role.equals(Roles.STUDENT)){
           UI.getCurrent().navigate(EditStudentProfileView.class);
       }
       if(role.equals(Roles.COMPANY)){
           UI.getCurrent().navigate(EditCompanyProfileView.class);
       }
       Text text = new Text("You fucked up das is nur ein User kein student oder ne firma");
       add(text);

    }


}
