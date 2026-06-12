package spring_lab3_notifications.demo;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;
import spring_lab3_notifications.demo.model.dto.UserDto;
import spring_lab3_notifications.demo.model.entity.User;
import spring_lab3_notifications.demo.repository.UserRepository;
import spring_lab3_notifications.demo.service.UserService;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * Часть 5 методички: {@code verify()} — убедиться, что репозиторий вызван.
 */
@ExtendWith(MockitoExtension.class)
class UserServiceVerifyTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserService userService;

    @Test
    void shouldCallSaveOnRepository() {
        UserDto dto = new UserDto();
        dto.setName("Иван");
        dto.setEmail("ivan@example.com");
        dto.setPassword("secret12");

        when(passwordEncoder.encode("secret12")).thenReturn("hash");
        when(userRepository.save(any(User.class))).thenAnswer(invocation -> invocation.getArgument(0));

        userService.createUser(dto);

        verify(userRepository, times(1)).save(any(User.class));
    }
}
