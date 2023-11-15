package de.hbrs.inf.inf_se2_wise23_teamname_not_found.views;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.Text;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.HasDynamicTitle;
import com.vaadin.flow.router.Route;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.Roles;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.services.AuthenticationService;

import javax.annotation.security.RolesAllowed;

@Route("")
@RolesAllowed({Roles.USER, Roles.COMPANY,Roles.STUDENT})
public class MainView extends Composite<VerticalLayout> implements HasDynamicTitle {

    private final AuthenticationService authenticationService;

    @Override
    public String getPageTitle() {
        return this.getTranslation("view.main.title");
    }

    public MainView(AuthenticationService authenticationService) {
        this.authenticationService = authenticationService;

        Text button = new Text("Logged in");
        this.getContent().add(button);

        Button button1 = new Button("Log out");
        this.getContent().add(button1);

        button1.addClickListener(event -> this.authenticationService.logout());
    }
}
