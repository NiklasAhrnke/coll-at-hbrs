package de.hbrs.inf.inf_se2_wise23_teamname_not_found.views;


import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.HasComponents;
import com.vaadin.flow.component.HasStyle;
import com.vaadin.flow.component.dependency.StyleSheet;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Main;
import com.vaadin.flow.component.html.OrderedList;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.select.Select;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.component.tabs.Tabs;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.server.auth.AnonymousAllowed;
import com.vaadin.flow.theme.lumo.LumoUtility.AlignItems;
import com.vaadin.flow.theme.lumo.LumoUtility.Display;
import com.vaadin.flow.theme.lumo.LumoUtility.FontSize;
import com.vaadin.flow.theme.lumo.LumoUtility.Gap;
import com.vaadin.flow.theme.lumo.LumoUtility.JustifyContent;
import com.vaadin.flow.theme.lumo.LumoUtility.ListStyleType;
import com.vaadin.flow.theme.lumo.LumoUtility.Margin;
import com.vaadin.flow.theme.lumo.LumoUtility.MaxWidth;
import com.vaadin.flow.theme.lumo.LumoUtility.Padding;
import com.vaadin.flow.theme.lumo.LumoUtility.TextColor;

@Route(value = "aktuelleBewerbungen", layout = MainLayout.class)
@AnonymousAllowed
public class ActualAppStudentView extends Composite<VerticalLayout> implements HasComponents, HasStyle {
  private OrderedList imageContainer;
  public ActualAppStudentView(){
    VerticalLayout headerContainerH = new VerticalLayout();

//Logo von dem Unternehmen einfügen
   //imageContainer.add(new ImageGallery2ViewCard("bla","blabla"));


    addClassNames("image-gallery2-view");
    addClassNames(MaxWidth.SCREEN_LARGE, Margin.Horizontal.AUTO, Padding.Bottom.LARGE, Padding.Horizontal.LARGE);

    HorizontalLayout container = new HorizontalLayout();
    container.addClassNames(AlignItems.CENTER, JustifyContent.BETWEEN);

    VerticalLayout headerContainer = new VerticalLayout();
    //Tabs
    Tab tab1 = new Tab("Profil");
    Tab tab2 = new Tab("Unterlagen");
    Tab tab3 = new Tab("Aktuelle Bewerbungen");
    Tab tab4 = new Tab("Einstellungen");
    Tab tab5 = new Tab("Benachrichtigungen");
    Tabs tabs = new Tabs(tab1, tab2, tab3, tab4, tab5);
    tabs.setOrientation(Tabs.Orientation.VERTICAL);
    tabs.setHeight("240px");
    tabs.setWidth("240px");
    container.add(tabs);
    H2 header = new H2("Aktuelle Bewerbungen");
    header.addClassNames(Margin.Bottom.NONE, Margin.Top.XLARGE, FontSize.XXXLARGE);
    container.add(header);
    VerticalLayout container2 = new VerticalLayout();
    container.addClassNames(AlignItems.END, JustifyContent.END);
    Select<String> sortBy = new Select<>();
    sortBy.setLabel("Sortieren nach");
    sortBy.setItems("neue zuerst", "alte zuerst");
    sortBy.setValue("neue zuerst");

    imageContainer = new OrderedList();
    imageContainer.addClassNames(Gap.MEDIUM, Display.GRID, ListStyleType.NONE, Margin.NONE, Padding.NONE);

    container2.add(sortBy);
    container.add(container2);

    headerContainerH.add(container,headerContainer);

    container.add(headerContainer,sortBy);
    getContent().add(headerContainerH, imageContainer);

  }




  }

