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
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.SearchControl;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.exception.EmptySearchException;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.AdvertisementDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.CompanyDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.Roles;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.components.MainLayout;
import org.springframework.beans.factory.annotation.Autowired;

import javax.annotation.security.RolesAllowed;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

@Route(value = "searchResults", layout = MainLayout.class)
@RolesAllowed({Roles.STUDENT})
public class SearchResultsView extends Composite<VerticalLayout> implements HasDynamicTitle {

    ArrayList<AdvertisementDTO> searchResults;
    @Autowired
    SearchControl searchControl;

    @Override
    public String getPageTitle() {
        return this.getTranslation("view.main.title");
    }

    public SearchResultsView() {

        searchResults = (ArrayList<AdvertisementDTO>) UI.getCurrent().getSession().getAttribute("searchResults");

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
            List<AdvertisementDTO> advertisementDTOList = null;
            try {
                advertisementDTOList = searchControl.searchResults(searchInput.getValue(), locationInput.getValue());
            } catch (EmptySearchException e) {
                throw new RuntimeException(e);
            }
            UI.getCurrent().getSession().setAttribute("searchResults", advertisementDTOList);
            UI.getCurrent().getPage().reload();
            //TODO
        });
        searchButton.setId("searchButton"); // Added ID to the search button

        //Search Results Grid
        Grid<AdvertisementDTO> advertisementGrid = new Grid<>();
        advertisementGrid.setSelectionMode(Grid.SelectionMode.NONE);

        advertisementGrid.addColumn(AdvertisementDTO::getAdvertisement_category_name).setHeader("Kategorie").setAutoWidth(true).setFlexGrow(0);
        advertisementGrid.addColumn(AdvertisementDTO::getTitle).setHeader("Titel").setAutoWidth(true).setFlexGrow(0);
        advertisementGrid.addColumn(advertisementDTO -> advertisementDTO.getCompany().getName()).setHeader("Unternehmen").setAutoWidth(true).setFlexGrow(0);
        advertisementGrid.addColumn(AdvertisementDTO -> AdvertisementDTO.getCompany().getTown()).setHeader("Standort").setAutoWidth(true).setFlexGrow(0);
        advertisementGrid.addColumn(advertisementDTO -> {
            return  "vor " + ChronoUnit.HOURS.between(advertisementDTO.getCreationDate(), Instant.now()) + " Stunden";
        }).setHeader("Erstellt").setAutoWidth(true).setFlexGrow(0).setSortable(true);
        advertisementGrid.addThemeVariants(GridVariant.LUMO_NO_BORDER);
        advertisementGrid.setAllRowsVisible(true);

        advertisementGrid.getStyle().set("margin-top", "50px");
        advertisementGrid.getStyle().set("line-height", "50px");

        advertisementGrid.addItemClickListener(item -> {
            //example_dialog.open();
            //TODO: open the respective dialog
        });
        AdvertisementDTO[] searchResultsGrid = new AdvertisementDTO [searchResults.size()];
        int i = 0;

            for (AdvertisementDTO advertisementDTO : searchResults) {
                System.out.println(advertisementDTO.getTitle());
                CompanyDTO company = new CompanyDTO();
                company.setName(advertisementDTO.getCompany().getName());
                company.setTown(advertisementDTO.getAddress().getTown());

                AdvertisementDTO advertisement = new AdvertisementDTO();
                Long l = (Long) advertisementDTO.getAdvertisementCategory().getName();
                advertisement.setAdvertisement_category_name(l.toString());
                advertisement.setTitle(advertisementDTO.getTitle());
                advertisement.setCompany(company);
                advertisement.setCreationDate(advertisementDTO.getCreationDate().minusSeconds(3600));

                searchResultsGrid[i++] = advertisement;
            }

        advertisementGrid.setItems(searchResultsGrid);

        //Example Advertisements
        AdvertisementDTO advertisement1 = new AdvertisementDTO();
        advertisement1.setAdvertisement_category_name("Praktikum");
        advertisement1.setTitle("Softwareentwickler - Künstliche Intelligenz (KI) (m/w/d)");
        advertisement1.setCompany(company1);
        advertisement1.setCreationDate(Instant.now().minusSeconds(3600));
        advertisement1.setEmployment_type_name("Vollzeit");
        advertisement1.setMinSalary(12.0);
        advertisement1.setMaxSalary(14.0);
        advertisement1.setStartOffDate(Instant.now());
        advertisement1.setQualifications("Lorem Ipsmum");
        advertisement1.setWorkDescription("Lorem Ipsum");
        advertisement1.setBenefits("Lorem Ipsum");
        AdvertisementDTO advertisement2 = new AdvertisementDTO();
        advertisement2.setAdvertisement_category_name("Berufseinsteiger");
        advertisement2.setTitle("Sachbearbeiterinnen und Sachbearbeiter (m/w/d)");
        advertisement2.setCompany(company2);
        advertisement2.setCreationDate(Instant.now().minusSeconds(7200));


        //TODO: Anzeigen entsprechend der Suche laden und mit .setItems dem Grid hinzufügen

        advertisementGrid.addItemClickListener(item -> {
           // AdvertisementDetailsComponent.createAdvertisementDetailsComponent(advertisement1);
            //TODO: open the respective dialog
        });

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