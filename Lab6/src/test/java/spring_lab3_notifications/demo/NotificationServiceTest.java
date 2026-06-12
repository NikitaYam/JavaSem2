package spring_lab3_notifications.demo;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import spring_lab3_notifications.demo.model.dto.NotificationDto;
import spring_lab3_notifications.demo.model.entity.Notification;
import spring_lab3_notifications.demo.model.entity.User;
import spring_lab3_notifications.demo.model.enums.NotificationChannel;
import spring_lab3_notifications.demo.model.enums.NotificationStatus;
import spring_lab3_notifications.demo.repository.NotificationRepository;
import spring_lab3_notifications.demo.repository.UserRepository;
import spring_lab3_notifications.demo.service.NotificationService;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

/** Части 6–7 методички + самостоятельные задания по {@link NotificationService}. */
@ExtendWith(MockitoExtension.class)
class NotificationServiceTest {

    @Mock
    private NotificationRepository notificationRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private NotificationService notificationService;

    @Test
    void shouldCreateNotification() {
        User user = new User();
        user.setId(1L);
        user.setEmail("ivan@example.com");

        NotificationDto dto = new NotificationDto();
        dto.setRecipientId(1L);
        dto.setTitle("Напоминание");
        dto.setMessage("Завтра пара по Spring");
        dto.setChannel(NotificationChannel.EMAIL);

        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(notificationRepository.save(any(Notification.class))).thenAnswer(invocation -> {
            Notification n = invocation.getArgument(0);
            n.setId(10L);
            return n;
        });

        NotificationDto result = notificationService.createNotification(dto);

        assertNotNull(result);
        assertEquals("Напоминание", result.getTitle());
        assertEquals(NotificationChannel.EMAIL, result.getChannel());
        assertEquals(NotificationStatus.CREATED, result.getStatus());
        assertEquals(1L, result.getRecipientId());
    }

    @Test
    void getNotificationById_returnsMappedDto() {
        User user = new User();
        user.setId(2L);

        Notification stored = Notification.builder()
                .recipient(user)
                .title("Title")
                .message("Body")
                .channel(NotificationChannel.SMS)
                .status(NotificationStatus.SENT)
                .build();
        stored.setId(44L);

        when(notificationRepository.findById(44L)).thenReturn(Optional.of(stored));

        NotificationDto result = notificationService.getNotificationById(44L);

        assertEquals(44L, result.getId());
        assertEquals("Title", result.getTitle());
        assertEquals(2L, result.getRecipientId());
    }

    @Test
    void getNotificationById_throwsWhenNotFound() {
        when(notificationRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> notificationService.getNotificationById(1L));
    }

    @Test
    void shouldThrowWhenUserNotFound() {
        NotificationDto dto = new NotificationDto();
        dto.setTitle("Напоминание");
        dto.setMessage("Сообщение");
        dto.setChannel(NotificationChannel.EMAIL);
        dto.setRecipientId(99L);

        when(userRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> notificationService.createNotification(dto));
    }
}
