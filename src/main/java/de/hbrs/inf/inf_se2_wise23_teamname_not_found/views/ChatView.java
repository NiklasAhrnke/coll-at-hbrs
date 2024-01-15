package de.hbrs.inf.inf_se2_wise23_teamname_not_found.views;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.avatar.Avatar;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.html.Anchor;
import com.vaadin.flow.component.html.AnchorTarget;
import com.vaadin.flow.component.html.H6;
import com.vaadin.flow.component.html.Hr;
import com.vaadin.flow.component.messages.MessageInput;
import com.vaadin.flow.component.messages.MessageList;
import com.vaadin.flow.component.messages.MessageListItem;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.*;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.ChatControl;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.CompanyDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.StudentDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.ChatMessage;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.User;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.Roles;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.SessionKeyStrings;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.components.MainLayout;

import javax.annotation.security.RolesAllowed;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Route(value = "chat/:peerUUID?", layout = MainLayout.class)
@RolesAllowed({Roles.COMPANY, Roles.STUDENT})
public class ChatView extends Composite<VerticalLayout> implements HasDynamicTitle, BeforeEnterObserver {

    User myself;
    User peer;

    private final ChatControl chatControl;

    @Override
    public String getPageTitle() {
        return this.getTranslation("view.ChatView.title");
    }

    public ChatView(ChatControl chatControl) {
        this.chatControl = chatControl;
    }

    @Override
    public void beforeEnter(BeforeEnterEvent event) {
        event.getRouteParameters().get("peerUUID").ifPresent(parameter -> {
            UUID peerUUID = UUID.fromString(parameter);
            this.peer = this.chatControl.getPeerUser2(peerUUID);
        });

        Object currentUser = UI.getCurrent().getSession().getAttribute(SessionKeyStrings.CURRENT_USER);
        if (UI.getCurrent().getSession().getAttribute(SessionKeyStrings.USER_ROLE).equals(Roles.STUDENT)) {
            StudentDTO user = (StudentDTO) currentUser;
            myself = this.chatControl.getPeerUser2(user.getUserId());
        } else {
            CompanyDTO user = (CompanyDTO) currentUser;
            myself = this.chatControl.getPeerUser2(user.getUserId());
        }
        createView();
    }

    public void createView() {
        MessageList list = new MessageList();
        MessageInput input = new MessageInput();


        HorizontalLayout PersonItem1 = new HorizontalLayout();

        ComboBox<String> comboBox = new ComboBox<>("User:");

        List<String> usernames = chatControl.getChatableUsers().stream().map(User::getUsername).collect(Collectors.toList());
        comboBox.setItems(usernames);
        comboBox.setPlaceholder("Select chat peer!");
        if (peer != null) {
            var peerUsername = peer.getUsername();
            comboBox.setValue(peerUsername);
        }
        PersonItem1.add(comboBox);

        comboBox.addValueChangeListener(submitEvent -> {
            var nameSelected = submitEvent.getValue();
            User userSelected = chatControl.getUserByUsername(nameSelected);

            var redirectUrl = "chat/" + String.valueOf(userSelected.getUserId());
            UI.getCurrent().getPage().executeJs("document.location = '/ " + redirectUrl + "';");
            // UI.getCurrent().navigate(ChatView.class, new RouteParameters("peerUUID", String.valueOf(userSelected.getUserId())));
        });

        PersonItem1.setAlignItems(FlexComponent.Alignment.CENTER);

        VerticalLayout PersonItemList = new VerticalLayout();
        PersonItemList.add(PersonItem1, new Hr());

        for (User user : this.chatControl.getPastChatPeers(myself)) {
            if (user.equals(peer)) {
                continue;
            }
            HorizontalLayout PersonItem2 = new HorizontalLayout();
            var name = user.getUsername();
            var anchor = new Anchor("chat/" + user.getUserId(), name);
            anchor.setTarget(AnchorTarget.TOP);
            PersonItem2.add(new Avatar(name), anchor);
            PersonItem2.setAlignItems(FlexComponent.Alignment.CENTER);
            PersonItemList.add(PersonItem2);
        }

        PersonItemList.addClassName("PersonItemList");
        PersonItemList.setWidth("30%");

        VerticalLayout chatBox = new VerticalLayout();
        if (peer != null) {
            List<MessageListItem> messageListItems = new ArrayList<MessageListItem>();

            input.addSubmitListener(submitEvent -> {
                this.chatControl.sendMessage(submitEvent.getValue(), myself, peer);
                UI.getCurrent().getPage().reload();
            });
            input.setWidthFull();

            for (ChatMessage chatMessage : this.chatControl.getTupleChatHistory(myself, peer)) {
                MessageListItem message = new MessageListItem(
                        chatMessage.getText(),
                        chatMessage.getTimeStamp().toInstant(ZoneOffset.UTC),
                        chatMessage.getSender().getUsername());

                if (chatMessage.getSender().getUserId() == myself.getUserId()) {
                    message.setUserColorIndex(1);
                } else {
                    message.setUserColorIndex(2);
                }
                messageListItems.add(message);
            }
            list.setItems(messageListItems);
            list.setWidthFull();

            chatBox = new VerticalLayout(list, input);
            chatBox.expand(list);
            chatBox.setClassName("Chat");
        }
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