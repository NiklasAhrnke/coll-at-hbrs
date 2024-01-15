package de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.company;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.grid.ColumnTextAlign;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.grid.GridVariant;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.HasDynamicTitle;
import com.vaadin.flow.router.Route;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.AdvertisementDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.Roles;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.components.MainLayout;

import javax.annotation.security.RolesAllowed;

@Route(value = "companyMainView", layout = MainLayout.class)
@RolesAllowed({Roles.COMPANY})
public class CompanyMainView extends Composite<VerticalLayout> implements HasDynamicTitle {

    @Override
    public String getPageTitle() {
        return this.getTranslation("view.companyMain.title");
    }

    public CompanyMainView() {

        //Title
        H2 title = new H2("Meine Anzeigen");

        //Grid
        Grid<AdvertisementDTO> advertisementGrid = new Grid<>();
        advertisementGrid.setSelectionMode(Grid.SelectionMode.NONE);

        advertisementGrid.addColumn(AdvertisementDTO::getAdvertisement_category_name).setHeader("Kategorie");
        advertisementGrid.addColumn(AdvertisementDTO::getTitle).setHeader("Titel").setAutoWidth(true).setFlexGrow(0);
        advertisementGrid.addComponentColumn(AdvertisementDTO -> {
            Button editButton = new Button("Edit");
            editButton.addClickListener(event -> {
                //TODO: open EditAdvertismentView
            });
            return editButton;
        }).setTextAlign(ColumnTextAlign.END);

        advertisementGrid.addThemeVariants(GridVariant.LUMO_NO_BORDER);
        advertisementGrid.setAllRowsVisible(true);

        //New Advertisement Button
        Button newAdvertismentButton = new Button("Neue Anzeige");
        newAdvertismentButton.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        newAdvertismentButton.addClickListener(event -> {
            //TODO: open CreateAdvertisementView
        });

        //Example Advertisements
        AdvertisementDTO advertisement1 = new AdvertisementDTO();
        advertisement1.setAdvertisement_category_name("Praktikum");
        advertisement1.setTitle("Softwareentwickler - Künstliche Intelligenz (KI) (m/w/d)");
        AdvertisementDTO advertisement2 = new AdvertisementDTO();
        advertisement2.setAdvertisement_category_name("Berufseinsteiger");
        advertisement2.setTitle("Sachbearbeiterinnen und Sachbearbeiter (m/w/d)");

        advertisementGrid.setItems(advertisement1, advertisement2);

        //TODO: Erstellte Anzeigen vom angemeldeten Unternehmen laden und mit .setItems dem Grid hinzufügen

        //Spacer
        Label spacer = new Label("");
        spacer.setHeight("1em");

        //Layouts
        VerticalLayout mainView = new VerticalLayout();
        mainView.add(title, advertisementGrid, spacer, newAdvertismentButton);
        mainView.setMaxWidth("900px");
        mainView.getStyle().set("align-self", "center");

        VerticalLayout layout = getContent();
        layout.add(mainView);
    }
}
