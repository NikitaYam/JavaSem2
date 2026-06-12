package spring_lab3_notifications.demo;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;
import spring_lab3_notifications.demo.model.dto.RegisterRequest;
import spring_lab3_notifications.demo.model.entity.User;
import spring_lab3_notifications.demo.repository.UserRepository;
import spring_lab3_notifications.demo.service.AuthService;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/** Самостоятельное задание: {@link AuthService} и {@code verify(..., times(1))}. */
@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private AuthService authService;

    @Test
    void register_encodesPasswordAndSavesUserOnce() {
        RegisterRequest request = new RegisterRequest();
        request.setName("Новый пользователь");
        request.setEmail("new@example.com");
        request.setPassword("secret12");

        when(passwordEncoder.encode("secret12")).thenReturn("ENCODED");
        when(userRepository.save(any(User.class))).thenAnswer(invocation -> invocation.getArgument(0));

        authService.register(request);

        verify(passwordEncoder, times(1)).encode("secret12");
        verify(userRepository, times(1)).save(any(User.class));
    }
}
