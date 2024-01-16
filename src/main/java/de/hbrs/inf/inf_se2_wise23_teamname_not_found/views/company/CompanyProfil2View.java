package de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.company;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.router.Route;

import com.vaadin.flow.component.avatar.Avatar;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.*;


import com.vaadin.flow.component.dependency.Uses;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.H6;
import com.vaadin.flow.component.html.Hr;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.theme.lumo.LumoUtility.Gap;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.Roles;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.components.MainLayout;
import com.vaadin.flow.component.details.Details;
import com.vaadin.flow.component.html.Span;






import javax.annotation.security.RolesAllowed;

@Route(value = "CompanyProfile", layout = MainLayout.class)
@Uses(Icon.class)
@RolesAllowed({Roles.COMPANY, Roles.STUDENT})
public class CompanyProfil2View extends Composite<VerticalLayout> {
  public CompanyProfil2View() {
    VerticalLayout layoutColumn2 = new VerticalLayout();
    Avatar avatar = new Avatar(); // Bild vom Unternehmen
    H1 h1 = new H1();
    H6 h6 = new H6();
    Hr hr = new Hr();
    Paragraph textMedium = new Paragraph();
    HorizontalLayout layoutRow = new HorizontalLayout();
    Hr hr2 = new Hr();
    Hr hr3 = new Hr();
    Hr hr4 = new Hr();
    Hr hr5 = new Hr();
    HorizontalLayout layoutRow2 = new HorizontalLayout();
    getContent().setWidth("100%");
    getContent().getStyle().set("flex-grow", "1");
    layoutColumn2.setWidthFull();
    getContent().setFlexGrow(1.0, layoutColumn2);
    layoutColumn2.setWidth("100%");
    layoutColumn2.getStyle().set("flex-grow", "1");
    avatar.setName("Firstname Lastname");
    layoutColumn2.setAlignSelf(FlexComponent.Alignment.CENTER, avatar);
    avatar.setWidth("80px");
    avatar.setHeight("80px");
    h1.setText("Name des Unternehmens");// verknüpfen
    layoutColumn2.setAlignSelf(FlexComponent.Alignment.CENTER, h1);
    h1.setWidth("max-content");
    h6.setText("Bereich des Unternehmens");// verknüpfen
    layoutColumn2.setAlignSelf(FlexComponent.Alignment.CENTER, h6);
    h6.setWidth("max-content");
    textMedium.setText(
            "Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor incididunt ut labore et dolore magna aliqua.");//Beschreibung des Unternehmens
    layoutColumn2.setAlignSelf(FlexComponent.Alignment.CENTER, textMedium);
    textMedium.setWidth("500px");
    textMedium.setHeight("150px");
    textMedium.getStyle().set("font-size", "var(--lumo-font-size-m)");


    Span website = new Span("www.unternehmen.de");
    Span facebook = new Span("Unternehmen ");
    Span twitter = new Span("Unternehmen");
    Span insta = new Span("Unternehmen");
    Span linkedin = new Span("Unternehmen");
    Span xing = new Span("Unternehmen");

    VerticalLayout content = new VerticalLayout(website, facebook, twitter, insta, linkedin, xing);
    content.setSpacing(false);
    content.setPadding(false);

    Details details = new Details("Social Media", content);
    details.setOpened(true);
    //buttonSecondary.setText("Button");
    layoutColumn2.setAlignSelf(FlexComponent.Alignment.CENTER, details);
    details.setWidth("min-content");
//Bewertung muss noch hinzugefügt werden
    /*ratingStars = new Rating();
    ratingStars.setMax(5); // Setzen Sie die maximale Anzahl von Sternen
    add(ratingStars);*/




    layoutRow.setWidthFull();
    layoutColumn2.setFlexGrow(1.0, layoutRow);
    layoutRow.addClassName(Gap.MEDIUM);
    layoutRow.setWidth("100%");
    layoutRow.getStyle().set("flex-grow", "1");
    layoutRow2.setWidthFull();
    layoutColumn2.setFlexGrow(1.0, layoutRow2);
    layoutRow2.addClassName(Gap.MEDIUM);
    layoutRow2.setWidth("100%");
    layoutRow2.getStyle().set("flex-grow", "1");
    getContent().add(layoutColumn2);
    layoutColumn2.add(avatar);
    layoutColumn2.add(h1);
    layoutColumn2.add(hr4);
    layoutColumn2.add(h6);
    layoutColumn2.add(hr);
    layoutColumn2.add(textMedium);
    layoutColumn2.add(hr3);
    layoutColumn2.add(details);
    layoutColumn2.add(layoutRow);
    layoutColumn2.add(hr2);
    layoutColumn2.add(layoutRow2);
    layoutColumn2.add(hr5);




  }
}

