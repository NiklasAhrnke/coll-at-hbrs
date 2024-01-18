package de.hbrs.inf_se2_wise23_teamname_not_found.junitTests;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.ChatControl;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.ChatMessage;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.Notification;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.User;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.ChatMessageRepository;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.NotificationRepository;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import java.time.ZoneId;
import java.util.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ChatControlTest {

    @Mock
    private UserRepository userRepository;

    @Spy
    private ChatMessageRepository chatMessageRepository;

    @Spy
    NotificationRepository notificationRepository;

    @InjectMocks
    private ChatControl chatControl = new ChatControl();

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @DisplayName("ChatControl getUserByUsername returns user")
    @Test
    public void testGetUserByUsername() {
        User user = new User();
        Mockito.when(userRepository.findUserByUsername("test")).thenReturn(user);
        assertEquals(user, chatControl.getUserByUsername("test"));
    }

    @DisplayName("ChatControl getChatableUsers return empty set when no users are Chatable")
    @Test
    public void testGetChatableUsersEmpty() {
        assertEquals(0, chatControl.getChatableUsers().size());
    }

    @DisplayName("ChatControl getChatableUsers returns users")
    @Test
    public void testGetChatableUsers() {
        Set<User> users = new HashSet<User>();
        List<User> userList = new LinkedList<>();
        User user1 = new User();
        User user2 = new User();
        users.add(user1);
        users.add(user2);
        userList.add(user1);
        userList.add(user2);
        Mockito.when(userRepository.findAll()).thenReturn(userList);
        assertEquals(users, chatControl.getChatableUsers());
    }

    @DisplayName("ChatControl getPeerUser2 returns correct user")
    @Test
    public void testGetPeerUser2() {
        User user = new User();
        UUID uuid = new UUID(12, 12);
        Mockito.when(userRepository.findUserByUserId(uuid)).thenReturn(user);
        assertEquals(user, chatControl.getPeerUser2(uuid));
    }

    @DisplayName("ChatControl getSenderChatHistory returns correct chat history")
    @Test
    public void testGetSenderChatHistory() {
        User user = new User();
        List<ChatMessage> chatMessageList = new LinkedList<>();
        ChatMessage chatMessage = new ChatMessage();
        chatMessageList.add(chatMessage);
        Mockito.when(chatMessageRepository.findChatMessagesBySenderAndPeer(user, user)).thenReturn(chatMessageList);
        assertEquals(chatMessageList, chatControl.getSenderChatHistory(user, user));
    }

    @DisplayName("ChatControl getTupleChatHistory returns correct chat history")
    @Test
    public void testGetTupleChatHistory() {
        User user = new User();
        List<ChatMessage> chatMessageList = new LinkedList<>();
        ChatMessage chatMessage = new ChatMessage();
        chatMessage.setTimeStamp(new Date().toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime());
        chatMessageList.add(chatMessage);
        Mockito.when(chatMessageRepository.findChatMessagesBySenderAndPeer(user, user)).thenReturn(chatMessageList);
        List<ChatMessage> newList = new ArrayList<>();
        newList.addAll(chatMessageList);
        newList.addAll(chatMessageList);
        assertEquals(newList, chatControl.getTupleChatHistory(user, user));
    }

    @DisplayName("ChatControl getPastChatPeers returns correct chat peers")
    @Test
    public void testGetPastChatPeers() {
        User user = new User();
        List<User> userList = new LinkedList<>();
        userList.add(user);
        Mockito.when(chatMessageRepository.findDistinctPeersMessageSendTo(user)).thenReturn(userList);
        Mockito.when(chatMessageRepository.findDistinctPeersMessageReceivedFrom(user)).thenReturn(userList);
        Set<User> users = new HashSet<>();
        users.add(user);
        assertEquals(users, chatControl.getPastChatPeers(user));
    }

    @DisplayName("ChatControl sendMessage saves message and createsNotification")
    @Test
    public void testSendMessage() {
        User sender = new User();
        User peer = new User(new UUID(12, 12), "test","test","test", new byte[0], false, null, null);
        sender.setUsername("sender");
        Mockito.when(userRepository.findUserByUserId(Mockito.any())).thenReturn(sender);
        chatControl.sendMessage("test", sender, peer);
        Mockito.verify(chatMessageRepository, Mockito.times(1)).save(ArgumentMatchers.any(ChatMessage.class));
        Mockito.verify(notificationRepository, Mockito.times(1)).save(ArgumentMatchers.any(Notification.class));
    }


}
