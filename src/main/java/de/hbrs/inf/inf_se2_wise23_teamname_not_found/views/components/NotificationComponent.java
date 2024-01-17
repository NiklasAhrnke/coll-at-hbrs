package de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.components;

import com.vaadin.flow.component.Text;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;

public class NotificationComponent {

    public static void createNotificationComponent(String text) {
        Notification errorNotification = new Notification();
        errorNotification.addThemeVariants(NotificationVariant.LUMO_ERROR);
        Div divText = new Div(new Text(text));
        Button closeButton = new Button(new Icon("lumo", "cross"));
        closeButton.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
        closeButton.getElement().setAttribute("aria-label", "Close");
        closeButton.addClickListener(clickEvent -> {
            errorNotification.close();
        });
        errorNotification.add(new HorizontalLayout(divText, closeButton));
        errorNotification.setPosition(Notification.Position.BOTTOM_END);
        errorNotification.setDuration(3000);
        errorNotification.open();
    }
}
