package de.hbrs.inf.inf_se2_wise23_teamname_not_found.views;

import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.icon.Icon;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.services.AuthenticationService;
import com.vaadin.flow.component.applayout.AppLayout;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;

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

        Icon notifications = new Icon("lumo", "bell");
        notifications.setSize("50px");
        notifications.setColor("#808080");
        notifications.addClickListener(event -> {
            //TODO
        });

        Icon settings = new Icon("lumo", "cog");
        settings.setSize("50px");
        settings.setColor("#808080");
        settings.addClickListener(event -> {
            //TODO
        });

        Icon logout = new Icon("lumo", "arrow-right");
        logout.setSize("50px");
        logout.setColor("#808080");
        logout.addClickListener(event -> this.authenticationService.logout());

        HorizontalLayout header_buttons = new HorizontalLayout();
        header_buttons.add(notifications, settings, logout);
        header_buttons.setAlignItems(FlexComponent.Alignment.CENTER);

        HorizontalLayout header = new HorizontalLayout(hbrs_logo, header_buttons);
        header.setMaxHeight("90px");
        header.setPadding(true);

        header.setDefaultVerticalComponentAlignment(FlexComponent.Alignment.CENTER);
        header.setWidth("100%");
        header.addClassNames("py-0", "px-m");

        header.setJustifyContentMode(FlexComponent.JustifyContentMode.BETWEEN);

        addToNavbar(header);

    }
}