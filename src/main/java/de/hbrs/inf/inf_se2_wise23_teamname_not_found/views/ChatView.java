package de.hbrs.inf.inf_se2_wise23_teamname_not_found.views;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.avatar.Avatar;
import com.vaadin.flow.component.html.H6;
import com.vaadin.flow.component.html.Hr;
import com.vaadin.flow.component.messages.MessageInput;
import com.vaadin.flow.component.messages.MessageList;
import com.vaadin.flow.component.messages.MessageListItem;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.HasDynamicTitle;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.server.auth.AnonymousAllowed;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.Roles;
import javax.annotation.security.RolesAllowed;
import java.time.LocalDateTime;
import java.time.ZoneOffset;

@Route(value = "Chat", layout = MainLayout.class)
@AnonymousAllowed
@RolesAllowed({Roles.COMPANY,Roles.STUDENT})
public class ChatView extends Composite<VerticalLayout> implements HasDynamicTitle {

    MessageList list = new MessageList();       //Vaadin Message List Component
    MessageInput input = new MessageInput();    //Vaadin Message Input Component
    MessageListItem message1;   //hardcoded Message
    MessageListItem message2;   //hardcoded Message



    @Override
    public String getPageTitle() {
        return this.getTranslation("view.CreateAdvertisementView.title");
    }

    public ChatView() {

        input.addSubmitListener(submitEvent -> {
            //TODO
        });
        input.setWidthFull();

        //hardcoded Messages
        message1 = new MessageListItem(
                "Hallo ich will mich bewerben!",
                LocalDateTime.now().minusDays(1).toInstant(ZoneOffset.UTC),
                "Uwe Unterberg");
        message1.setUserColorIndex(1);

        message2 = new MessageListItem(
                "Cool sie sind eingestellt.",
                LocalDateTime.now().minusDays(1).toInstant(ZoneOffset.UTC),
                "Unternehmen GmbH");
        message2.setUserColorIndex(2);

        list.setItems(message1, message2);
        list.setWidthFull();

        HorizontalLayout PersonItem1 = new HorizontalLayout();
        PersonItem1.add(new Avatar("Unternehmen GmbH"), new H6("Unternehmen GmbH"));
        PersonItem1.setAlignItems(FlexComponent.Alignment.CENTER);

        HorizontalLayout PersonItem2 = new HorizontalLayout();
        PersonItem2.add(new Avatar("Capitol AG"), new H6("Capitol AG"));
        PersonItem2.setAlignItems(FlexComponent.Alignment.CENTER);

        VerticalLayout PersonItemList = new VerticalLayout();
        PersonItemList.add(PersonItem1, new Hr(), PersonItem2);
        PersonItemList.addClassName("PersonItemList");
        PersonItemList.setWidth("30%");

        VerticalLayout chatBox = new VerticalLayout(list, input);
        chatBox.expand(list);
        chatBox.setClassName("Chat");
        chatBox.setWidth("70%");

        HorizontalLayout chatLayout = new HorizontalLayout();
        chatLayout.add(PersonItemList, chatBox);
        chatLayout.setHeight("700px");
        chatLayout.setWidth("1100px");
        chatLayout.setSpacing(false);

        this.getContent().add(chatLayout);
        this.getContent().setSizeFull();
        this.getContent().setAlignItems(FlexComponent.Alignment.CENTER);
        this.getContent().setJustifyContentMode(FlexComponent.JustifyContentMode.CENTER);

    }

}