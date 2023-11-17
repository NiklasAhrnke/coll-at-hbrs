package de.hbrs.inf.inf_se2_wise23_teamname_not_found.views;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.Image;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.services.AuthenticationService;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.MainView;
import com.vaadin.flow.component.applayout.AppLayout;
import com.vaadin.flow.component.applayout.DrawerToggle;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.HighlightConditions;
import com.vaadin.flow.router.RouterLink;
import com.vaadin.flow.server.PWA;

public class MainLayout extends AppLayout {

    private final AuthenticationService authenticationService;

    public MainLayout(AuthenticationService authenticationService) {
        this.authenticationService = authenticationService;
        createHeader();
    }

    private void createHeader() {

        H1 logo = new H1("Vaadin CRM");
        logo.addClassNames("text-l", "m-m");

        Image hbrs_logo = new Image("themes/my-theme/HBRS_logo.png", "HBRS_logo");
        hbrs_logo.setWidth("75px");

        Button logout = new Button();
        logout.setText("Logout");
        logout.addClickListener(event -> this.authenticationService.logout());

        HorizontalLayout header = new HorizontalLayout(hbrs_logo, logout);
        header.setMaxHeight("90px");
        header.setPadding(true);

        header.setDefaultVerticalComponentAlignment(FlexComponent.Alignment.CENTER);
        header.setWidth("100%");
        header.addClassNames("py-0", "px-m");

        header.setJustifyContentMode(FlexComponent.JustifyContentMode.BETWEEN);

        addToNavbar(header);

    }
}