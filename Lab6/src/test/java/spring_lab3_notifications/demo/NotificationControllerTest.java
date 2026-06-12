package spring_lab3_notifications.demo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import spring_lab3_notifications.demo.model.dto.NotificationDto;
import spring_lab3_notifications.demo.model.enums.NotificationChannel;
import spring_lab3_notifications.demo.model.enums.NotificationStatus;
import spring_lab3_notifications.demo.service.NotificationService;

import java.time.LocalDateTime;
import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Часть 10 методички: MockMvc + mock {@link NotificationService}.
 * Из-за широкого component-scan в AppConfig web-slice поднимает лишние бины,
 * поэтому здесь используется полный контекст с отключенными servlet-фильтрами.
 */
@SpringBootTest
@AutoConfigureMockMvc(addFilters = false)
class NotificationControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private NotificationService notificationService;

    @Test
    void getAll_returnsOk() throws Exception {
        when(notificationService.getAllNotifications()).thenReturn(List.of());

        mockMvc.perform(get("/notifications/all"))
                .andExpect(status().isOk());
    }

    @Test
    void getById_returnsOkAndJsonBody() throws Exception {
        NotificationDto dto = new NotificationDto();
        dto.setId(5L);
        dto.setRecipientId(2L);
        dto.setTitle("t");
        dto.setMessage("m");
        dto.setChannel(NotificationChannel.EMAIL);
        dto.setStatus(NotificationStatus.CREATED);
        dto.setCreatedAt(LocalDateTime.parse("2024-06-01T10:00:00"));

        when(notificationService.getNotificationById(5L)).thenReturn(dto);

        mockMvc.perform(get("/notifications/5").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(5))
                .andExpect(jsonPath("$.title").value("t"));
    }
}
