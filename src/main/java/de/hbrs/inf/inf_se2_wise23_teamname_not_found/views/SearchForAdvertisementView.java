package de.hbrs.inf.inf_se2_wise23_teamname_not_found.views;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.Text;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.checkbox.CheckboxGroup;
import com.vaadin.flow.component.checkbox.CheckboxGroupVariant;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.Route;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.SearchControl;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.exception.EmptySearchException;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.AdvertisementDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.Roles;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.components.MainLayout;
import org.springframework.beans.factory.annotation.Autowired;

import javax.annotation.security.RolesAllowed;
import java.util.List;

@Route(value = "AnzeigeSuchen", layout = MainLayout.class)
@RolesAllowed({Roles.COMPANY,Roles.STUDENT})
public class SearchForAdvertisementView extends Composite<VerticalLayout>{
    @Autowired
    SearchControl sc;
 public SearchForAdvertisementView() {
   VerticalLayout layoutColumn2 = new VerticalLayout();
   HorizontalLayout layoutRow = new HorizontalLayout();
   VerticalLayout layoutColumn3 = new VerticalLayout();
   layoutColumn2.getStyle().set("flex-grow", "1");
   layoutColumn3.setWidth("100%");
   layoutColumn3.getStyle().set("flex-grow", "1");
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
       try {
           List<AdvertisementDTO> advertisementDTOList = sc.searchResults(searchInput.getValue(), locationInput.getValue());
           UI.getCurrent().getSession().setAttribute("searchResults", advertisementDTOList);
           UI.getCurrent().navigate(SearchResultsView.class);
       } catch (EmptySearchException e) {
           throw new RuntimeException(e);
       }
   });
   searchButton.setId("searchButton"); // Added ID to the search button

   HorizontalLayout searchArea = new HorizontalLayout();
   searchArea.add(searchInput, locationInput, searchButton);
   searchArea.getStyle().set("align-self", "center");
   searchArea.setWidth("100%");
   searchArea.setJustifyContentMode(FlexComponent.JustifyContentMode.CENTER);
   searchArea.setId("searchAreaLayout"); // Added ID to the search area layout

   VerticalLayout layout = getContent();
   layout.add(searchArea);
   layout.setId("mainLayout"); // Added ID to the main layout

   ComboBox comboBox = new ComboBox<>("Sortieren nach");
   comboBox.setItems("Neue zuerst", "Alte zuerst"); //kann man noch mehr hinzufügen
   layoutColumn2.setAlignSelf(FlexComponent.Alignment.END, comboBox);
   layoutColumn2.add(comboBox);

   CheckboxGroup<String> cBarbeitszeit = new CheckboxGroup<>();
   cBarbeitszeit.setLabel("Arbeitszeit");
   cBarbeitszeit.setItems("Vollzeit", "Teilzeit");
   CheckboxGroup<String> cBkategorie = new CheckboxGroup<>();
   cBkategorie.setLabel("Kategorie");
   cBkategorie.setItems("Berufseinsteiger","Praktikum", "Abschlussarbeit");
   CheckboxGroup<String> checkboxGroup1 = new CheckboxGroup<>();
   checkboxGroup1.setLabel("Gehalt");
   checkboxGroup1.setItems("<30000€","30000-35000€","35000-40000€","40000-45000€",">45000€");
   CheckboxGroup<String> checkboxGroup2 = new CheckboxGroup<>();
   checkboxGroup2.setLabel("Entfernung");
   checkboxGroup2.setItems("1km","2km", "5km", "10km", "20km", "50km");
   CheckboxGroup<String> checkboxGroup3 = new CheckboxGroup<>();
   checkboxGroup3.setLabel("Anzeigealter");
   checkboxGroup3.setItems("weniger als ein Tag","eine Woche","ein Monat", ">Monat");

   checkboxGroup1.addThemeVariants(CheckboxGroupVariant.LUMO_VERTICAL);
   checkboxGroup2.addThemeVariants(CheckboxGroupVariant.LUMO_VERTICAL);
   checkboxGroup3.addThemeVariants(CheckboxGroupVariant.LUMO_VERTICAL);
   cBkategorie.addThemeVariants(CheckboxGroupVariant.LUMO_VERTICAL);
   cBarbeitszeit.addThemeVariants(CheckboxGroupVariant.LUMO_VERTICAL);
   checkboxGroup1.addThemeVariants(CheckboxGroupVariant.LUMO_VERTICAL);
   layoutColumn3.add(cBarbeitszeit,cBkategorie,checkboxGroup1,checkboxGroup2,checkboxGroup3);

 getContent().add(layoutColumn2,layoutColumn3 );
 }
    }



