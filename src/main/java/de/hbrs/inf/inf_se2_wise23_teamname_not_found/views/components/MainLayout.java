package de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.components;

import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.avatar.Avatar;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.server.StreamResource;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.CompanyDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.StudentDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.services.AuthenticationService;
import com.vaadin.flow.component.applayout.AppLayout;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.Roles;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.SessionKeyStrings;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.ChatView;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.company.AppCompanyView;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.company.CompanyMainView;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.student.AppStudentView;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.student.MainView;

import java.io.ByteArrayInputStream;

public class MainLayout extends AppLayout {

    private final AuthenticationService authenticationService;

    public MainLayout(AuthenticationService authenticationService) {
        this.authenticationService = authenticationService;
        createHeader();
    }

    private void createHeader() {
        String role = (String) UI.getCurrent().getSession().getAttribute(SessionKeyStrings.USER_ROLE);

        H1 logo = new H1("Vaadin CRM");
        logo.addClassNames("text-l", "m-m");
        logo.setId("logoH1"); // Added ID to the logo

        Image hbrs_logo = new Image("themes/my-theme/HBRS_logo.png", "HBRS_logo");
        hbrs_logo.setWidth("75px");
        hbrs_logo.setId("hbrsLogoImage"); // Added ID to the hbrs logo
        hbrs_logo.addClickListener(event -> {
            if (UI.getCurrent().getSession().getAttribute(SessionKeyStrings.USER_ROLE).equals(Roles.STUDENT)) {
                UI.getCurrent().navigate(MainView.class);
            } else {
                UI.getCurrent().navigate(CompanyMainView.class);
            }
        });

        Div avatarContainer = new Div();
        Avatar avatar = new Avatar();
        avatar.setHeight("40px");
        avatar.setWidth("40px");
        avatar.setId("avatarIcon");
        Object currentUser = UI.getCurrent().getSession().getAttribute(SessionKeyStrings.CURRENT_USER);
        byte[] profilePicture;
        if (UI.getCurrent().getSession().getAttribute(SessionKeyStrings.USER_ROLE).equals(Roles.STUDENT)) {
            StudentDTO user = (StudentDTO) currentUser;
            profilePicture = user.getPicture();
        } else {
            CompanyDTO user = (CompanyDTO) currentUser;
            profilePicture = user.getPicture();
        }
        if (profilePicture != null) {
            StreamResource streamResource = new StreamResource("profilePicture", () -> new ByteArrayInputStream(profilePicture));
            avatar.setImageResource(streamResource);
        }
        avatarContainer.add(avatar);
        avatarContainer.setId("avatarContainer");
        avatarContainer.addClickListener(divClickEvent -> {
            if (role.equals(Roles.STUDENT)) {
                UI.getCurrent().navigate(AppStudentView.class);
            } else if (role.equals(Roles.COMPANY)) {
                UI.getCurrent().navigate(AppCompanyView.class);
            }
        });

        Icon notifications = new Icon("lumo", "bell");
        notifications.setSize("50px");
        notifications.setColor("#808080");
        notifications.addClickListener(event -> {
            if (UI.getCurrent().getSession().getAttribute(SessionKeyStrings.USER_ROLE).equals(Roles.STUDENT)) {
                UI.getCurrent().navigate(MainView.class);
            } else {
                UI.getCurrent().navigate(CompanyMainView.class);
            }
        });
        notifications.setId("notificationsIcon"); // Added ID to the notifications icon
        notifications.addClassName("pointerClass");

        Icon home = VaadinIcon.HOME.create();
        home.setSize("40px");
        home.setColor("#808080");
        home.addClickListener(event -> {
            if (UI.getCurrent().getSession().getAttribute(SessionKeyStrings.USER_ROLE).equals(Roles.STUDENT)) {
                UI.getCurrent().navigate(MainView.class);
            } else {
                UI.getCurrent().navigate(CompanyMainView.class);
            }
        });

        Icon chat = VaadinIcon.CHAT.create();
        chat.setSize("40px");
        chat.setColor("#808080");
        chat.addClickListener(event -> {
            UI.getCurrent().navigate(ChatView.class);
        });

        Icon logout = new Icon("lumo", "arrow-right");
        logout.setSize("50px");
        logout.setColor("#808080");
        logout.addClickListener(event -> this.showConfirmationDialog());
        logout.setId("logoutIcon"); // Added ID to the logout icon
        logout.addClassName("pointerClass");

        HorizontalLayout header_buttons = new HorizontalLayout();
        header_buttons.add(avatarContainer, home, chat, notifications, logout);
        header_buttons.setAlignItems(FlexComponent.Alignment.CENTER);
        header_buttons.setId("headerButtonsLayout"); // Added ID to the header buttons layout

        HorizontalLayout header = new HorizontalLayout(hbrs_logo, header_buttons);
        header.setMaxHeight("90px");
        header.setPadding(true);
        header.setId("headerLayout"); // Added ID to the header layout

        header.setDefaultVerticalComponentAlignment(FlexComponent.Alignment.CENTER);
        header.setWidth("100%");
        header.addClassNames("py-0", "px-m");

        header.setJustifyContentMode(FlexComponent.JustifyContentMode.BETWEEN);

        addToNavbar(header);
    }

    private void showConfirmationDialog() {
        Dialog dialog = new Dialog();
        VerticalLayout dialogLayout = new VerticalLayout();

        Button buttonDelete = new Button("Ausloggen");
        buttonDelete.addThemeVariants(ButtonVariant.LUMO_ERROR);
        buttonDelete.setWidthFull();
        buttonDelete.addClickListener(event -> {
            authenticationService.logout();
        });

        Button buttonCancel = new Button("Abbrechen");
        buttonCancel.addClickListener(event -> {
            dialog.close();
        });
        buttonCancel.setWidthFull();

        dialogLayout.add(buttonDelete, buttonCancel);
        dialog.add(dialogLayout);
        dialog.open();
    }
}