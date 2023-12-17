package de.hbrs.inf.inf_se2_wise23_teamname_not_found.views;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.HasDynamicTitle;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.server.auth.AnonymousAllowed;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.Roles;

import javax.annotation.security.RolesAllowed;

@Route(value = "Chat", layout = MainLayout.class)
@AnonymousAllowed
public class ChatView extends Composite<VerticalLayout> implements HasDynamicTitle {



    @Override
    public String getPageTitle() {
        return this.getTranslation("view.CreateAdvertisementView.title");
    }

    public ChatView() {

    }

}