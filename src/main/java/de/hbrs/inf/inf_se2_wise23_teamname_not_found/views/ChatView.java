package de.hbrs.inf.inf_se2_wise23_teamname_not_found.views;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.avatar.Avatar;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.html.*;
import com.vaadin.flow.component.messages.MessageInput;
import com.vaadin.flow.component.messages.MessageList;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.messages.MessageListItem;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.theme.lumo.LumoUtility.Gap;
import com.vaadin.flow.router.*;
import com.vaadin.flow.shared.Registration;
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

  private int counter = 0;

  VerticalLayout nestedList = new VerticalLayout();

  MessageList chatMessageList = new MessageList();
  MessageInput chatInput = new MessageInput();

  ComboBox<String> peerComboBox = new ComboBox<>("User:");
  Button button = new Button("User melden");

  Registration comboBoxRegistration;

  @Override
  public String getPageTitle() {
    return this.getTranslation("view.ChatView.title");
  }

  public ChatView(ChatControl chatControl) {
    this.chatControl = chatControl;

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

  @Override
  public void beforeEnter(BeforeEnterEvent event) {
    event.getRouteParameters().get("peerUUID").ifPresent(parameter -> {
      UUID peerUUID = UUID.fromString(parameter);
      var peer = this.chatControl.getPeerUser2(peerUUID);
      if (!myself.equals(peer)) {
        this.peer = peer;
      }
    });
    updateChat();
  }

  private void updateChat() {
    if (peer != null) {
      var peerUsername = peer.getUsername();
      comboBoxRegistration.remove();
      peerComboBox.setValue(peerUsername);
      updateComboBoxRegistration();

      List<MessageListItem> messageListItems = new ArrayList<>();
      for (ChatMessage chatMessage : this.chatControl.getTupleChatHistory(myself, peer)) {
        MessageListItem message = new MessageListItem(
                chatMessage.getText(),
                chatMessage.getTimeStamp().toInstant(ZoneOffset.UTC),
                chatMessage.getSender().getUsername());

        if (chatMessage.getSender().equals(myself)) {
          message.setUserColorIndex(1);
        } else {
          message.setUserColorIndex(2);
        }
        messageListItems.add(message);
      }
      chatMessageList.setItems(messageListItems);
      chatInput.setEnabled(true);
    } else {
      chatMessageList.setItems();
      chatInput.setEnabled(false);
    }
  }

  private void updateComboBoxRegistration() {
    comboBoxRegistration = peerComboBox.addValueChangeListener(submitEvent -> {
      var nameSelected = submitEvent.getValue();
      User userSelected = chatControl.getUserByUsername(nameSelected);
      UI.getCurrent().navigate(ChatView.class, new RouteParameters("peerUUID", String.valueOf(userSelected.getUserId())));
    });
  }

  private void updateLeftSideNavNestedList() {
    for (User user : this.chatControl.getPastChatPeers(myself)) {
      HorizontalLayout PersonItem2 = new HorizontalLayout();
      var name = user.getUsername();
      var param = new RouteParameters("peerUUID", String.valueOf(user.getUserId()));
      RouterLink anchor = new RouterLink(name, ChatView.class, param);

      PersonItem2.add(new Avatar(name), anchor);
      PersonItem2.setAlignItems(FlexComponent.Alignment.CENTER);
      nestedList.add(PersonItem2);
    }
  }

  private void createView() {
    HorizontalLayout PersonItem1 = new HorizontalLayout();

    List<String> usernames = chatControl.getChatableUsers().stream().map(User::getUsername).collect(Collectors.toList());
    peerComboBox.setItems(usernames);
    peerComboBox.setPlaceholder("Select chat peer!");
    PersonItem1.add(peerComboBox);

    updateComboBoxRegistration();
    HorizontalLayout h = new HorizontalLayout();

    button.addClickListener(clickEvent ->
            counter += 1);
    button.getStyle().set("margin", "10px 20px 20px 20px"); // top right bottom left


    PersonItem1.setAlignItems(FlexComponent.Alignment.CENTER);

    VerticalLayout leftSideNav = new VerticalLayout();
    leftSideNav.add(PersonItem1, new Hr());

    updateLeftSideNavNestedList();

    leftSideNav.add(nestedList);
    leftSideNav.addClassName("PersonItemList");
    leftSideNav.setWidth("30%");

    List<MessageListItem> messageListItems = new ArrayList<>();

    chatInput.addSubmitListener(submitEvent -> {
      this.chatControl.sendMessage(submitEvent.getValue(), myself, peer);
      nestedList.removeAll();
      updateLeftSideNavNestedList();
      updateChat();
    });
    chatInput.setEnabled(false);
    chatInput.setWidthFull();


    chatMessageList.setItems(messageListItems);
    chatMessageList.setWidthFull();


    VerticalLayout chatBox = new VerticalLayout(chatMessageList, chatInput, button);
    chatBox.expand(chatMessageList);
    chatBox.setClassName("Chat");

    chatBox.setWidth("70%");
    HorizontalLayout chatLayout = new HorizontalLayout();
    chatLayout.add(leftSideNav, chatBox);
    chatLayout.setHeight("700px");
    chatLayout.setWidth("1100px");
    chatLayout.setSpacing(false);

    this.getContent().add(chatLayout);
    this.getContent().setSizeFull();
    this.getContent().setAlignItems(FlexComponent.Alignment.CENTER);
    this.getContent().setJustifyContentMode(FlexComponent.JustifyContentMode.CENTER);
  }
}