package de.hbrs.inf.inf_se2_wise23_teamname_not_found.views;

import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.html.ListItem;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.theme.lumo.LumoUtility.AlignItems;
import com.vaadin.flow.theme.lumo.LumoUtility.Background;
import com.vaadin.flow.theme.lumo.LumoUtility.BorderRadius;
import com.vaadin.flow.theme.lumo.LumoUtility.Display;
import com.vaadin.flow.theme.lumo.LumoUtility.FlexDirection;
import com.vaadin.flow.theme.lumo.LumoUtility.FontSize;
import com.vaadin.flow.theme.lumo.LumoUtility.FontWeight;
import com.vaadin.flow.theme.lumo.LumoUtility.JustifyContent;
import com.vaadin.flow.theme.lumo.LumoUtility.Margin;
import com.vaadin.flow.theme.lumo.LumoUtility.Overflow;
import com.vaadin.flow.theme.lumo.LumoUtility.Padding;
import com.vaadin.flow.theme.lumo.LumoUtility.TextColor;
import com.vaadin.flow.theme.lumo.LumoUtility.Width;

public class ImageGallery2ViewCard extends ListItem {

  public ImageGallery2ViewCard(String text, String url) {
    addClassNames(Background.CONTRAST_5, Display.FLEX, FlexDirection.COLUMN, AlignItems.START, Padding.MEDIUM,
            BorderRadius.LARGE);

    Div div = new Div();
    div.addClassNames(Background.CONTRAST, Display.FLEX, AlignItems.CENTER, JustifyContent.CENTER,
            Margin.Bottom.MEDIUM, Overflow.HIDDEN, BorderRadius.MEDIUM, Width.FULL);
    div.setHeight("160px");

    //Bild vom Unternehmen
    Image image = new Image();
    image.setWidth("100%");
    image.setSrc(url);
    image.setAlt(text);

    div.add(image);

    Span header = new Span();
    header.addClassNames(FontSize.XLARGE, FontWeight.SEMIBOLD);
    //Title der Anzeige
    header.setText("Title");

    Span subtitle = new Span();
    subtitle.addClassNames(FontSize.SMALL, TextColor.SECONDARY);
    //Vollzeit, praktikum etc.
    subtitle.setText("Card subtitle");
    Span subtitle2 = new Span();
    subtitle.addClassNames(FontSize.SMALL, TextColor.SECONDARY);
    //Datum der Bewerbung
    subtitle.setText("Du hast dich am _______ für diese Stelle beworben");

    /*Span badge = new Span();
    badge.getElement().setAttribute("theme", "badge");
    badge.setText("Label");*/

    add(div, header, subtitle, subtitle2);

  }
}


