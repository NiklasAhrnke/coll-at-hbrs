package de.hbrs.inf.inf_se2_wise23_teamname_not_found.views;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.Text;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.grid.GridVariant;
import com.vaadin.flow.component.grid.HeaderRow;
import com.vaadin.flow.component.grid.dataview.GridListDataView;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.component.textfield.TextFieldVariant;
import com.vaadin.flow.data.value.ValueChangeMode;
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
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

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
        ArrayList<AdvertisementDTO> searchResults = (ArrayList<AdvertisementDTO>) UI.getCurrent().getSession().getAttribute("searchResults");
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

        DateTimeFormatter dateTimeFormatterWithoutTime = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");

        String[] categories = {this.getTranslation("view.CreateAdvertisementView.advertisementType.internship"),
                this.getTranslation("view.CreateAdvertisementView.advertisementType.careerStarter"),
                this.getTranslation("view.CreateAdvertisementView.advertisementType.thesis")
        };

        Grid.Column<AdvertisementDTO> categoryColumn = advertisementGrid.addColumn(advertisementDTO -> {
            if(advertisementDTO.getAdvertisement_category_name() == 0) {
                return categories[0];
            }
                return advertisementDTO.getAdvertisement_category_name() == 1 ? categories[1] : categories[2];
        }).setHeader("Kategorie").setAutoWidth(true).setFlexGrow(0).setSortable(true);
        Grid.Column<AdvertisementDTO> titleColumn = advertisementGrid.addColumn(AdvertisementDTO::getTitle).setHeader("Titel").setAutoWidth(true).setFlexGrow(0).setSortable(true);
        Grid.Column<AdvertisementDTO> companyColumn = advertisementGrid.addColumn(advertisementDTO -> advertisementDTO.getCompany().getName()).setHeader("Unternehmen").setAutoWidth(true).setFlexGrow(0).setSortable(true);
        Grid.Column<AdvertisementDTO> locationColumn = advertisementGrid.addColumn(AdvertisementDTO -> AdvertisementDTO.getCompany().getTown()).setHeader("Standort").setAutoWidth(true).setFlexGrow(0).setSortable(true);
        advertisementGrid.addColumn(advertisement -> {
            LocalDate localDate = LocalDate.parse(advertisement.getCreationDate().toString(), dateTimeFormatterWithoutTime);
            return localDate.format(outputFormatter);
        }).setHeader("Erstellt").setAutoWidth(true).setFlexGrow(0).setSortable(true);


        advertisementGrid.addComponentColumn(item -> {
            Button editButton = new Button("mehr");
            editButton.addClickListener(e -> AdvertisementDetailsComponent.createAdvertisementDetailsComponent(this.reportControl, item));
            return editButton;
        }).setWidth("150px").setFlexGrow(0);

        advertisementGrid.addThemeVariants(GridVariant.LUMO_NO_BORDER);
        advertisementGrid.setAllRowsVisible(true);

        advertisementGrid.getStyle().set("margin-top", "50px");
        advertisementGrid.getStyle().set("line-height", "50px");

        GridListDataView<AdvertisementDTO> dataView = advertisementGrid.setItems(searchResults);
        AdvertisementFilter advertisementFilter = new AdvertisementFilter(dataView);

        advertisementGrid.getHeaderRows().clear();
        HeaderRow headerRow = advertisementGrid.appendHeaderRow();

        headerRow.getCell(categoryColumn).setComponent(createFilterHeader(advertisementFilter::setCategory));
        headerRow.getCell(titleColumn).setComponent(createFilterHeader(advertisementFilter::setTitle));
        headerRow.getCell(companyColumn).setComponent(createFilterHeader(advertisementFilter::setCompany));
        headerRow.getCell(locationColumn).setComponent(createFilterHeader(advertisementFilter::setLocation));

        //Layouts
        HorizontalLayout searchArea = new HorizontalLayout();
        searchArea.add(searchInput, locationInput, searchButton);
        searchArea.getStyle().set("align-self", "center");
        searchArea.setWidth("100%");
        searchArea.setJustifyContentMode(FlexComponent.JustifyContentMode.CENTER);
        searchArea.setId("searchAreaLayout"); // Added ID to the search area layout

        HorizontalLayout searchResultsLayout = new HorizontalLayout();
        searchResultsLayout.add(advertisementGrid);
        searchResultsLayout.getStyle().set("align-self", "center");

        VerticalLayout layout = getContent();
        layout.add(searchArea, searchResultsLayout);
        layout.setId("mainLayout"); // Added ID to the main layout
    }

    private static Component createFilterHeader(Consumer<String> filterChangeConsumer) {
        TextField textField = new TextField();
        textField.setValueChangeMode(ValueChangeMode.EAGER);
        textField.setClearButtonVisible(true);
        textField.addThemeVariants(TextFieldVariant.LUMO_SMALL);
        textField.setWidthFull();
        textField.getStyle().set("max-width", "100%");
        textField.addValueChangeListener(
                e -> filterChangeConsumer.accept(e.getValue()));
        VerticalLayout layout = new VerticalLayout(textField);
        layout.getThemeList().clear();
        layout.getThemeList().add("spacing-xs");

        return layout;
    }

    private static class AdvertisementFilter {
        private final GridListDataView<AdvertisementDTO> dataView;

        private String category;
        private String title;
        private String company;
        private String location;

        public AdvertisementFilter(GridListDataView<AdvertisementDTO> dataView) {
            this.dataView = dataView;
            this.dataView.addFilter(this::test);
        }

        public void setCategory(String category) {
            this.category = category;
            this.dataView.refreshAll();
        }

        public void setTitle(String title) {
            this.title = title;
            this.dataView.refreshAll();
        }

        public void setCompany(String company) {
            this.company = company;
            this.dataView.refreshAll();
        }

        public void setLocation(String location) {
            this.location = location;
            this.dataView.refreshAll();
        }

        public boolean test(AdvertisementDTO advertisement) {
            String[] categories = {"Praktikum", "Berufseinsteiger", "Abschlussarbeit"};
            System.out.println(category);
            System.out.println(categories[(int) advertisement.getAdvertisement_category_name()]);
            boolean matchesCategory = matches(categories[(int) advertisement.getAdvertisement_category_name()], category);
            boolean matchesTitle = matches(advertisement.getTitle(), title);
            boolean matchesCompany = matches(advertisement.getCompany().getName(), company);
            boolean matchesLocation = matches(advertisement.getCompany().getTown(), location);

            return matchesCategory && matchesTitle && matchesCompany && matchesLocation;
        }

        private boolean matches(String value, String searchTerm) {
            return searchTerm == null || searchTerm.isEmpty() || value.toLowerCase().contains(searchTerm.toLowerCase());
        }
    }
}
