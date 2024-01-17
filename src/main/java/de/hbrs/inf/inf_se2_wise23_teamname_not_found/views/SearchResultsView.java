package de.hbrs.inf.inf_se2_wise23_teamname_not_found.views;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.Text;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.grid.GridVariant;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.HasDynamicTitle;
import com.vaadin.flow.router.Route;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.ReportControl;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.SearchControl;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.exception.EmptySearchException;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.AdvertisementDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.Roles;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.components.AdvertisementDetailsComponent;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.components.MainLayout;

import javax.annotation.security.RolesAllowed;
import java.util.ArrayList;
import java.util.List;

@Route(value = "searchResults", layout = MainLayout.class)
@RolesAllowed({Roles.STUDENT})
public class SearchResultsView extends Composite<VerticalLayout> implements HasDynamicTitle {

    private final SearchControl searchControl;
    private final ReportControl reportControl;

    @Override
    public String getPageTitle() {
        return this.getTranslation("view.main.title");
    }

    public SearchResultsView(SearchControl searchControl, ReportControl reportControl) {
        this.searchControl = searchControl;
        ArrayList<AdvertisementDTO> searchResults1 = (ArrayList<AdvertisementDTO>) UI.getCurrent().getSession().getAttribute("searchResults");
        this.reportControl = reportControl;

        //SearchField
        TextField searchInput = new TextField();
        searchInput.setPrefixComponent(new Div(new Text(this.getTranslation("view.main.search.input.prefix"))));
        searchInput.setSuffixComponent(VaadinIcon.SEARCH.create());
        searchInput.setWidth("20%");
        searchInput.setId("searchInputTextField"); // Added ID to the search input

        TextField locationInput = new TextField();
        locationInput.setPrefixComponent(new Div(new Text(this.getTranslation("view.main.location.input.prefix"))));
        locationInput.setSuffixComponent(VaadinIcon.MAP_MARKER.create());
        locationInput.setWidth("20%");
        locationInput.setId("locationInputTextField"); // Added ID to the location input

        Button searchButton = new Button();
        searchButton.setText(this.getTranslation("view.main.search.button.text"));
        searchButton.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        searchButton.setWidth("10%");
        searchButton.addClickListener(event -> {
            List<AdvertisementDTO> advertisementDTOList;
            try {
                advertisementDTOList = this.searchControl.searchResults(searchInput.getValue(), locationInput.getValue());
            } catch (EmptySearchException e) {
                throw new RuntimeException(e);
            }
            UI.getCurrent().getSession().setAttribute("searchResults", advertisementDTOList);
            UI.getCurrent().getPage().reload();
        });
        searchButton.setId("searchButton"); // Added ID to the search button

        //Search Results Grid
        Grid<AdvertisementDTO> advertisementGrid = new Grid<>();
        advertisementGrid.setSelectionMode(Grid.SelectionMode.NONE);

        String[] categories = {this.getTranslation("view.CreateAdvertisementView.advertisementType.internship"),
                this.getTranslation("view.CreateAdvertisementView.advertisementType.careerStarter"),
                this.getTranslation("view.CreateAdvertisementView.advertisementType.thesis")
        };

        advertisementGrid.addColumn(advertisementDTO -> {
            if(advertisementDTO.getAdvertisement_category_name() == 0) {
                return categories[0];
            }
                return advertisementDTO.getAdvertisement_category_name() == 1 ? categories[1] : categories[2];
        }).setHeader("Kategorie").setAutoWidth(true).setFlexGrow(0);
        advertisementGrid.addColumn(AdvertisementDTO::getTitle).setHeader("Titel").setAutoWidth(true).setFlexGrow(0);
        advertisementGrid.addColumn(advertisementDTO -> advertisementDTO.getCompany().getName()).setHeader("Unternehmen").setAutoWidth(true).setFlexGrow(0);
        advertisementGrid.addColumn(AdvertisementDTO -> AdvertisementDTO.getCompany().getTown()).setHeader("Standort").setAutoWidth(true).setFlexGrow(0);
        /*advertisementGrid.addColumn(advertisementDTO -> {
            return  "vor " + ChronoUnit.HOURS.between(advertisementDTO.getCreationDate().atStartOfDay(ZoneId.systemDefault()), Instant.now()) + " Stunden";
        }).setHeader("Erstellt").setAutoWidth(true).setFlexGrow(0).setSortable(true);*/


        advertisementGrid.addComponentColumn(item -> {
            Button editButton = new Button("mehr");
            editButton.addClickListener(e -> AdvertisementDetailsComponent.createAdvertisementDetailsComponent(this.reportControl, item));
            return editButton;
        }).setWidth("150px").setFlexGrow(0);

        advertisementGrid.addThemeVariants(GridVariant.LUMO_NO_BORDER);
        advertisementGrid.setAllRowsVisible(true);

        advertisementGrid.getStyle().set("margin-top", "50px");
        advertisementGrid.getStyle().set("line-height", "50px");

        advertisementGrid.setItems(searchResults1);


        //Layouts
        HorizontalLayout searchArea = new HorizontalLayout();
        searchArea.add(searchInput, locationInput, searchButton);
        searchArea.getStyle().set("align-self", "center");
        searchArea.setWidth("100%");
        searchArea.setJustifyContentMode(FlexComponent.JustifyContentMode.CENTER);
        searchArea.setId("searchAreaLayout"); // Added ID to the search area layout

        HorizontalLayout searchResults = new HorizontalLayout();
        searchResults.add(advertisementGrid);
        searchResults.getStyle().set("align-self", "center");

        VerticalLayout layout = getContent();
        layout.add(searchArea, searchResults);
        layout.setId("mainLayout"); // Added ID to the main layout
    }
}
