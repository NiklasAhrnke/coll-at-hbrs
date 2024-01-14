package de.hbrs.inf.inf_se2_wise23_teamname_not_found.views;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.Text;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.grid.ColumnTextAlign;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.grid.GridVariant;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.HasDynamicTitle;
import com.vaadin.flow.router.Route;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.AdvertisementDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.CompanyDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.Roles;
import net.bytebuddy.matcher.IsNamedMatcher;
import org.checkerframework.checker.units.qual.C;

import javax.annotation.security.RolesAllowed;
import java.awt.*;
import java.time.Instant;
import java.time.temporal.ChronoUnit;

@Route(value = "searchResults", layout = MainLayout.class)
@RolesAllowed({Roles.STUDENT})
public class SearchResultsView extends Composite<VerticalLayout> implements HasDynamicTitle {

    @Override
    public String getPageTitle() {
        return this.getTranslation("view.main.title");
    }

    public SearchResultsView() {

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
            //TODO
        });
        searchButton.setId("searchButton"); // Added ID to the search button

        //Example Dialog
        Dialog example_dialog = new Dialog();
        example_dialog.setHeaderTitle("Softwareentwickler - Künstliche Intelligenz (KI) (m/w/d)");

        HorizontalLayout firstRow = new HorizontalLayout();
        TextField arbeitsverhältnis = new TextField("Arbeitsverhältnis");
        arbeitsverhältnis.setValue("Vollzeit");
        arbeitsverhältnis.setReadOnly(true);
        TextField min_gehalt = new TextField("Minimum Gehalt");
        min_gehalt.setValue("12€ pro Stunde");
        min_gehalt.setReadOnly(true);
        TextField max_gehalt = new TextField("Maximum Gehalt");
        max_gehalt.setValue("14€ pro Stunde");
        max_gehalt.setReadOnly(true);
        TextField arbeitsbeginn = new TextField("Arbeitsbeginn");
        arbeitsbeginn.setValue("01.12.2023");
        arbeitsbeginn.setReadOnly(true);
        firstRow.add(arbeitsverhältnis, min_gehalt, max_gehalt, arbeitsbeginn);

        TextArea qualifikationen = new TextArea("Qualifikationen");
        qualifikationen.setValue("Lorem ipsum dolor sit amet, consetetur sadipscing elitr, sed diam nonumy eirmod tempor invidunt ut labore et dolore magna aliquyam erat, sed diam voluptua. At vero eos et accusam et justo duo dolores et ea rebum. Stet clita kasd gubergren, no sea takimata sanctus est Lorem ipsum dolor sit amet.");
        qualifikationen.setReadOnly(true);
        qualifikationen.setWidthFull();
        TextArea tätigkeitsbeschreibung = new TextArea("Tätigkeitsbeschreibung");
        tätigkeitsbeschreibung.setValue("Lorem ipsum dolor sit amet, consetetur sadipscing elitr, sed diam nonumy eirmod tempor invidunt ut labore et dolore magna aliquyam erat, sed diam voluptua. At vero eos et accusam et justo duo dolores et ea rebum. Stet clita kasd gubergren, no sea takimata sanctus est Lorem ipsum dolor sit amet.");
        tätigkeitsbeschreibung.setReadOnly(true);
        tätigkeitsbeschreibung.setWidthFull();
        TextArea vorteile = new TextArea("Vorteile");
        vorteile.setValue("Lorem ipsum dolor sit amet, consetetur sadipscing elitr, sed diam nonumy eirmod tempor invidunt ut labore et dolore magna aliquyam erat, sed diam voluptua. At vero eos et accusam et justo duo dolores et ea rebum. Stet clita kasd gubergren, no sea takimata sanctus est Lorem ipsum dolor sit amet.");
        vorteile.setReadOnly(true);
        vorteile.setWidthFull();

        TextField unternehmen = new TextField("Unternehmen");
        unternehmen.setValue("Cyberdyne Systems");
        unternehmen.setReadOnly(true);

        VerticalLayout dialogLayout = new VerticalLayout();
        dialogLayout.add(firstRow, qualifikationen, tätigkeitsbeschreibung, vorteile, unternehmen);
        example_dialog.add(dialogLayout);

        Button apply = new Button("Bewerben");
        apply.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        apply.addClickListener(event -> {
            //TODO: Navigate to ApplicationView
        });

        Button back = new Button("Zurück");
        back.addClickListener(event -> {
            example_dialog.close();
        });

        Button report = new Button("Melden");
        report.addThemeVariants(ButtonVariant.LUMO_PRIMARY, ButtonVariant.LUMO_ERROR);
        report.getStyle().set("margin-right", "auto");
        report.addClickListener(event -> {
            //TODO: implement report function
        });

        example_dialog.getFooter().add(report, back, apply);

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
            example_dialog.open();
            //TODO: open the respective dialog
        });

        //Example Companys
        CompanyDTO company1 = new CompanyDTO();
        company1.setName("Cyberdyne Systems");
        company1.setTown("Fremont");
        CompanyDTO company2 = new CompanyDTO();
        company2.setName("Dunder Mifflin Paper Company, Inc.");
        company2.setTown("Scranton");

        //Example Advertisements
        AdvertisementDTO advertisement1 = new AdvertisementDTO();
        advertisement1.setAdvertisement_category_name("Praktikum");
        advertisement1.setTitle("Softwareentwickler - Künstliche Intelligenz (KI) (m/w/d)");
        advertisement1.setCompany(company1);
        advertisement1.setCreationDate(Instant.now().minusSeconds(3600));
        AdvertisementDTO advertisement2 = new AdvertisementDTO();
        advertisement2.setAdvertisement_category_name("Berufseinsteiger");
        advertisement2.setTitle("Sachbearbeiterinnen und Sachbearbeiter (m/w/d)");
        advertisement2.setCompany(company2);
        advertisement2.setCreationDate(Instant.now().minusSeconds(7200));

        advertisementGrid.setItems(advertisement1, advertisement2);

        //TODO: Anzeigen entsprechend der Suche laden und mit .setItems dem Grid hinzufügen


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