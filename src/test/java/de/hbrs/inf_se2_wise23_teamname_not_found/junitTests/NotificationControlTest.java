package de.hbrs.inf_se2_wise23_teamname_not_found.junitTests;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.NotificationControl;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.Notification;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.NotificationRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class NotificationControlTest {

    @Spy
    private NotificationRepository notificationRepository;

    @InjectMocks
    private NotificationControl notificationControl;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        notificationControl = new NotificationControl(notificationRepository);
    }

    @DisplayName("NotificationControl getAllUnreadNotifications returns empty list when no notifications are unread and correct list when there are some")
    @Test
    public void testGetAllUnreadNotifications() {
        List<Notification> notificationList = new ArrayList<>();
        Mockito.when(notificationRepository.findNotificationsByUser_UserIdAndVisitedIsFalse(Mockito.any())).thenReturn(notificationList);
        assertEquals(new ArrayList<>(), notificationControl.getAllUnreadNotifications(Mockito.any()));
        notificationList.add(new Notification());
        assertEquals(notificationList, notificationControl.getAllUnreadNotifications(Mockito.any()));
    }

    @DisplayName("NotificationControl setNotificationListToRead saves all notifications")
    @Test
    public void testSetNotificationListToRead() {
        List<Notification> notificationList = new ArrayList<>();
        notificationList.add(new Notification());
        notificationList.add(new Notification());
        notificationList.add(new Notification());
        notificationControl.setNotificationListToRead(notificationList);
        Mockito.verify(notificationRepository, Mockito.times(1)).saveAll(notificationList);
    }




}
