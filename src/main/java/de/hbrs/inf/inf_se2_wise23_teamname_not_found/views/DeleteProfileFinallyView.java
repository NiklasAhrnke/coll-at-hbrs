package de.hbrs.inf.inf_se2_wise23_teamname_not_found.views;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.HasDynamicTitle;

import com.vaadin.flow.router.Route;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.ProfileControl;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.exception.UserDeprecatedException;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.Roles;

import javax.annotation.security.RolesAllowed;

// TODO: Deprecated (Needs to be deleted)
@Route("profile/delete_finally")
@RolesAllowed({Roles.COMPANY,Roles.STUDENT})
public class DeleteProfileFinallyView extends Composite<VerticalLayout> implements HasDynamicTitle {

    private final ProfileControl profileControl;

    @Override
    public String getPageTitle() {
        return this.getTranslation("view.deleteProfileFinallyView.title");
    }

    public DeleteProfileFinallyView (ProfileControl profileControl) {
        this.profileControl = profileControl;

        Button delete = new Button(this.getTranslation("view.deleteProfileFinallyView.delete-finally"));
        delete.setId("deleteButton"); // Added ID to the delete button
        delete.addClickListener( event -> {
            try {
                this.profileControl.deprecateUser();
                System.out.println("User Status: gelöscht");

            } catch (UserDeprecatedException e) {
                System.out.println("User already deprecated");
            }
        });

        VerticalLayout layout = getContent();
        layout.add(delete);
        layout.setSizeFull();
    }
}