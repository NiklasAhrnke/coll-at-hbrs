package de.hbrs.inf.inf_se2_wise23_teamname_not_found.views;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.HasDynamicTitle;
import com.vaadin.flow.router.Route;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.Roles;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.ProfileControl;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.exception.ProfileAlreadyExists;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.User;

import org.springframework.beans.factory.annotation.Autowired;

import javax.annotation.security.RolesAllowed;

@Route("profile/create/student")
@RolesAllowed({Roles.CREATE_PROFILE})
public class CreateStudentProfile extends Composite<VerticalLayout> implements HasDynamicTitle {

    @Autowired
    private ProfileControl control;

    @Override
    public String getPageTitle() {
        return this.getTranslation("view.createStudentProfile.title");
    }

    public CreateStudentProfile() {
        HorizontalLayout horizontalLayout = new HorizontalLayout();

        Button submit = new Button();
        submit.setText(this.getTranslation("view.createStudentProfile.button.submit"));
        submit.addClickListener(event -> {

            try {
                this.control.createStudentProfile(this.getCurrentUser());
                this.navigateToMain();

            } catch (ProfileAlreadyExists ex) {
                this.navigateToLogin();
            }
        });

        Button cancel = new Button();
        cancel.setText(this.getTranslation("view.createStudentProfile.button.cancel"));
        cancel.addClickListener(event -> this.navigateToCreateProfile());

        horizontalLayout.add(submit, cancel);

        this.getContent().add(horizontalLayout);
    }

    private User getCurrentUser() {
        return (User) UI.getCurrent().getSession().getAttribute("current_user");
    }

    private void navigateToMain() {
        UI.getCurrent().navigate(MainView.class);
    }

    private void navigateToCreateProfile() {
        UI.getCurrent().navigate(ChooseProfile.class);
    }
    private void navigateToLogin() {
        UI.getCurrent().navigate(LoginView.class);
    }
}
