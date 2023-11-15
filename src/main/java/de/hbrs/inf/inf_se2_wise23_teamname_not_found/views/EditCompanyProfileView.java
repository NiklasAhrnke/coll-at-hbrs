package de.hbrs.inf.inf_se2_wise23_teamname_not_found.views;

import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Route;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.Roles;

import javax.annotation.security.RolesAllowed;

@Route("editCompanyProfile")
@RolesAllowed({Roles.USER, Roles.COMPANY,Roles.STUDENT})
public class EditCompanyProfileView extends VerticalLayout {
    public EditCompanyProfileView(){

    }
}
