package de.hbrs.inf.inf_se2_wise23_teamname_not_found.Views;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Route;

import javax.annotation.security.RolesAllowed;

@Route("")
@RolesAllowed({"USER", "ADMIN"})
public class MainView extends VerticalLayout {

    public MainView() {
        Button button = new Button();
        button.setText("Logged in");
        add(button);
    }
}
