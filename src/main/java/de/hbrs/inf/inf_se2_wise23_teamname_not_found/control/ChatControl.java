package de.hbrs.inf.inf_se2_wise23_teamname_not_found.control;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.ChatMessage;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.Notification;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.User;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.ChatMessageRepository;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.NotificationRepository;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Stream;


@Component
public class ChatControl {
    @Autowired
    UserRepository userRepository;

    @Autowired
    ChatMessageRepository chatMessageRepository;
    @Autowired
    NotificationRepository notificationRepository;

    public User getUserByUsername(String name) {
        return userRepository.findUserByUsername(name);
    }

    public Set<User> getChatableUsers() {
        Set<User> users = new HashSet<User>(userRepository.findAll());
        return users;
    }


    public User getPeerUser2(UUID uuid) {
        User user = userRepository.findUserByUserId(uuid);
        return user;
    }

    public List<ChatMessage> getSenderChatHistory(User sender, User peer) {
        var msgs = chatMessageRepository.findChatMessagesBySenderAndPeer(sender, peer);
        return msgs;
    }

    public List<ChatMessage> getTupleChatHistory(User user1, User user2) {
        var msg1 = getSenderChatHistory(user1, user2);
        var msg2 = getSenderChatHistory(user2, user1);

        List<ChatMessage> newList = new ArrayList<>(Stream.concat(msg1.stream(), msg2.stream()).toList());
        newList.sort(Comparator.comparing(ChatMessage::getTimeStamp));
        return newList;
    }

    public Set<User> getPastChatPeers(User peer) {
        var peers1 = chatMessageRepository.findDistinctPeersMessageSendTo(peer);
        var peers2 = chatMessageRepository.findDistinctPeersMessageReceivedFrom(peer);
        Set<User> peers = new HashSet<User>();
        peers.addAll(peers1);
        peers.addAll(peers2);
        return peers;
    }

    public void sendMessage(String text, User sender, User peer) {
        ChatMessage chatMessage = new ChatMessage();
        chatMessage.setSender(sender);
        chatMessage.setPeer(peer);
        chatMessage.setText(text);
        chatMessage.setTimeStamp(LocalDateTime.now());
        chatMessageRepository.save(chatMessage);
        createNotification(peer.getUserId(), "Neue Chatnachricht von " + sender.getUsername());
    }

    private void createNotification(UUID userID, String title) {
        User user = userRepository.findUserByUserId(userID);
        Notification notification = new Notification(
                null,
                user,
                title,
                false,
                LocalDateTime.now(),
                "chat"
        );
        notificationRepository.save(notification);
    }
}
