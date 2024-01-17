package de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.ChatMessage;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.Company;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

@Component
public interface ChatMessageRepository extends JpaRepository<ChatMessage, UUID> {
    List<ChatMessage> findChatMessagesBySenderAndPeer(User sender, User peer);

    @Query("SELECT DISTINCT p.peer FROM ChatMessage p WHERE p.sender = :user")
    List<User> findDistinctPeersMessageSendTo(User user);

    @Query("SELECT DISTINCT p.sender FROM ChatMessage p WHERE p.peer = :user")
    List<User> findDistinctPeersMessageReceivedFrom(User user);
}
