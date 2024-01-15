package de.hbrs.inf.inf_se2_wise23_teamname_not_found.views;

import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.applayout.AppLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.ParentLayout;
import com.vaadin.flow.component.button.Button;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.components.MainLayout;

@ParentLayout(MainLayout.class)
public class ProfileLayout extends AppLayout {

    public ProfileLayout() {
        VerticalLayout layoutColumn = new VerticalLayout();

        Button buttonPrimary = new Button();
        buttonPrimary.setText("Profil");
        buttonPrimary.addClickListener(event -> UI.getCurrent().navigate(CompanyProfileView.class));

        Button buttonPrimary2 = new Button();
        buttonPrimary2.setText("");
        buttonPrimary2.addClickListener(event -> UI.getCurrent().navigate(UnterlagenView.class));

        Button buttonPrimary3 = new Button();
        buttonPrimary3.setText("");
        buttonPrimary3.addClickListener(event -> UI.getCurrent().navigate(CurrentApplicationView.class));

        Button buttonPrimary4 = new Button();
        buttonPrimary4.setText("");
        buttonPrimary4.addClickListener(event -> UI.getCurrent().navigate(ProfileSettingsView.class));

        Button buttonPrimary5 = new Button();
        buttonPrimary5.setText("");
        buttonPrimary5.addClickListener(event -> UI.getCurrent().navigate(NotificationView.class));

        layoutColumn.add(buttonPrimary);
        layoutColumn.add(buttonPrimary2);
        layoutColumn.add(buttonPrimary3);
        layoutColumn.add(buttonPrimary4);
        layoutColumn.add(buttonPrimary5);

        addToNavbar(layoutColumn);
    }
}
