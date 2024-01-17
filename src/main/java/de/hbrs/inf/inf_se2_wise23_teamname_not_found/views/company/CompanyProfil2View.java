package de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.company;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.html.*;
import com.vaadin.flow.router.Route;

import com.vaadin.flow.component.avatar.Avatar;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.*;


import com.vaadin.flow.component.dependency.Uses;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.theme.lumo.LumoUtility.Gap;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.Roles;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.components.MainLayout;
import com.vaadin.flow.component.details.Details;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.avatar.Avatar;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.server.StreamResource;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.CompanyDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.StudentDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.services.AuthenticationService;
import com.vaadin.flow.component.applayout.AppLayout;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.Roles;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.SessionKeyStrings;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.ChatView;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.company.AppCompanyView;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.company.CompanyMainView;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.student.AppStudentView;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.student.MainView;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.data.value.ValueChangeMode;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.component.orderedlayout.FlexComponent.Alignment;



import javax.annotation.security.RolesAllowed;

@Route(value = "CompanyProfile", layout = MainLayout.class)
@Uses(Icon.class)
@RolesAllowed({Roles.COMPANY, Roles.STUDENT})
public class CompanyProfil2View extends Composite<VerticalLayout> {
  public CompanyProfil2View() {
    VerticalLayout layoutColumn2 = new VerticalLayout();
    Avatar avatar = new Avatar(); // Bild vom Unternehmen
    H1 h1 = new H1();
    H4 h4 = new  H4();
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


    Image stern1 = new Image("themes/my-theme/se.svg", "stern_ohne_füllung");
    Image stern2 = new Image("themes/my-theme/se.svg", "stern_ohne_füllung");
    Image stern3 = new Image("themes/my-theme/se.svg", "stern_ohne_füllung");
    Image stern4 = new Image("themes/my-theme/se.svg", "stern_ohne_füllung");
    Image stern5 = new Image("themes/my-theme/se.svg", "stern_ohne_füllung");
    Image stern21 = new Image("themes/my-theme/se2.svg", "stern_mit_füllung");
    Image stern22 = new Image("themes/my-theme/se2.svg", "stern_mit_füllung");
    Image stern23 = new Image("themes/my-theme/se2.svg", "stern_mit_füllung");
    Image stern24 = new Image("themes/my-theme/se2.svg", "stern_mit_füllung");
    Image stern25 = new Image("themes/my-theme/se2.svg", "stern_mit_füllung");

    //DIE BEWERTUNG VON STERNEN
    h4.setText("4.2");


    HorizontalLayout header_buttons = new HorizontalLayout();
    stern1.setWidth("35px");
    stern2.setWidth("35px");
    stern3.setWidth("35px");
    stern4.setWidth("35px");
    stern5.setWidth("35px");

    header_buttons.add(stern1,stern2, stern3, stern4,  stern4,stern5, h4);
    //header_buttons.setAlignItems(Alignment.END);
    layoutColumn2.setAlignSelf(FlexComponent.Alignment.CENTER, header_buttons);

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
    layoutColumn2.add(header_buttons);
    layoutColumn2.add(hr5);



  }
}

