package de.hbrs.inf.inf_se2_wise23_teamname_not_found.views;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.component.tabs.Tabs;
import com.vaadin.flow.router.HasDynamicTitle;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.server.auth.AnonymousAllowed;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.LoginControl;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.Roles;
import org.springframework.beans.factory.annotation.Autowired;

import javax.annotation.security.RolesAllowed;

@Route(value = "profile", layout = MainLayout.class)
@RolesAllowed({Roles.COMPANY,Roles.STUDENT})
@AnonymousAllowed
public class ProfileView extends Composite<VerticalLayout> implements HasDynamicTitle {
    @Override
    public String getPageTitle() {
        return this.getTranslation("view.profile.title");
    }

    public ProfileView() {

        Tab profile = new Tab(this.getTranslation("view.profile.tabs.profile"));
        Tab documents = new Tab(this.getTranslation("view.profile.tabs.documents"));
        Tab currentApplications = new Tab(this.getTranslation("view.profile.tabs.currentApplications"));
        Tab settings = new Tab(this.getTranslation("view.profile.tabs.settings"));
        Tab notifications = new Tab(this.getTranslation("view.profile.tabs.notifications"));

        Tabs tabs = new Tabs(profile, documents, currentApplications, settings, notifications);
        tabs.setOrientation(Tabs.Orientation.VERTICAL);
        tabs.setWidth("240px");

        this.getContent().add(tabs);

    }

}
