import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

public class UserServiceTest {

    @Test
    void testRegisterUser() {

        // Create Mock
        NotificationService notificationService =
                mock(NotificationService.class);

        // Inject Mock
        UserService userService =
                new UserService(notificationService);

        // Call Method
        userService.registerUser("Kavya");

        // Verify Interaction
        verify(notificationService)
                .sendNotification("Welcome Kavya");
    }
}