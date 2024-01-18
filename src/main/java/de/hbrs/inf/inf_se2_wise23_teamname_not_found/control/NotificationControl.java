package de.hbrs.inf.inf_se2_wise23_teamname_not_found.control;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.Notification;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.User;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.NotificationRepository;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

@Component
@AllArgsConstructor
public class NotificationControl {

    private final NotificationRepository notificationRepository;

    public List<Notification> getAllUnreadNotifications(UUID userID) {
        return notificationRepository.findNotificationsByUser_UserIdAndVisitedIsFalse(userID);
    }

    public void setNotificationListToRead(List<Notification> notificationList) {
        notificationList.forEach(notification -> {
            notification.setVisited(true);
        });
        notificationRepository.saveAll(notificationList);
    }
}
