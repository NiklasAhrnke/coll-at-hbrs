package de.hbrs.inf.inf_se2_wise23_teamname_not_found.views;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.Text;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.HasDynamicTitle;
import com.vaadin.flow.router.Route;

import com.vaadin.flow.server.auth.AnonymousAllowed;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.Roles;

import javax.annotation.security.RolesAllowed;

@Route(value = "", layout = MainLayout.class)
@RolesAllowed({Roles.COMPANY,Roles.STUDENT})
@AnonymousAllowed
public class MainView extends Composite<VerticalLayout> implements HasDynamicTitle {
    public MainView() {
        Text button = new Text("Logged in");
        this.getContent().add(button);
    }

    @Override
    public String getPageTitle() {
        return this.getTranslation("view.main.title");
    }
}
