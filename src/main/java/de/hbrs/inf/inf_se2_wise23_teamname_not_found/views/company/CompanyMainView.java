package de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.company;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.UI;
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
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.AdvertisementControl;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.AdvertisementDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.CompanyDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.Roles;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.SessionKeyStrings;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.CreateAdvertisementView;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.components.MainLayout;

import javax.annotation.security.RolesAllowed;
import java.util.LinkedList;
import java.util.List;

@Route(value = "companyMainView", layout = MainLayout.class)
@RolesAllowed({Roles.COMPANY})
public class CompanyMainView extends Composite<VerticalLayout> implements HasDynamicTitle {

    @Override
    public String getPageTitle() {
        return this.getTranslation("view.companyMain.title");
    }

    public CompanyMainView(AdvertisementControl advertisementControl) {
        System.out.println("HALLO=?");
        //Title
        H2 title = new H2("Meine Anzeigen");

        //Grid
        Grid<AdvertisementDTO> advertisementGrid = new Grid<>();
        advertisementGrid.setSelectionMode(Grid.SelectionMode.NONE);
        String[] categories = {this.getTranslation("view.CreateAdvertisementView.advertisementType.internship"),
                this.getTranslation("view.CreateAdvertisementView.advertisementType.careerStarter"),
                this.getTranslation("view.CreateAdvertisementView.advertisementType.thesis")

        };

        advertisementGrid.addColumn(event -> (event.getAdvertisement_category_name_AsString(categories))).setHeader("Kategorie");
        advertisementGrid.addColumn(AdvertisementDTO::getTitle).setHeader("Titel").setAutoWidth(true).setFlexGrow(0);
        advertisementGrid.addComponentColumn(AdvertisementDTO -> {
            Button editButton = new Button("Edit");
            editButton.addClickListener(event -> {
               UI.getCurrent().getSession().setAttribute(SessionKeyStrings.EDIT_AD_ID, AdvertisementDTO.getAdvertisementID());
               UI.getCurrent().navigate(EditAdvertisement3View.class);
            });
            return editButton;
        }).setTextAlign(ColumnTextAlign.END);

        advertisementGrid.addThemeVariants(GridVariant.LUMO_NO_BORDER);
        advertisementGrid.setAllRowsVisible(true);

        //New Advertisement Button
        Button newAdvertismentButton = new Button("Neue Anzeige");
        newAdvertismentButton.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        newAdvertismentButton.addClickListener(event -> {
            UI.getCurrent().navigate(CreateAdvertisementView.class);
        });
        List<AdvertisementDTO> advertisementDTOS = advertisementControl.getAllForCurrentUser();
        advertisementGrid.setItems(advertisementDTOS);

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
