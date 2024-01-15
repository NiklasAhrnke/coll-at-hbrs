package de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.student;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.Text;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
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
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.Roles;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.SearchResultsView;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.components.MainLayout;
import org.springframework.beans.factory.annotation.Autowired;

import javax.annotation.security.RolesAllowed;
import java.util.List;

@Route(value = "", layout = MainLayout.class)
@RolesAllowed({Roles.STUDENT})
public class MainView extends Composite<VerticalLayout> implements HasDynamicTitle {
    @Autowired
    SearchControl sc;
    @Override
    public String getPageTitle() {
        return this.getTranslation("view.main.title");
    }

    public MainView() {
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

            //TODO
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
    }
}