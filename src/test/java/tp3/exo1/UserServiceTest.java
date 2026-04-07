package tp3.exo1;

import org.example.tp3.exo1.User;
import org.example.tp3.exo1.UserRepository;
import org.example.tp3.exo1.UserService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    UserRepository userRepository;

    @InjectMocks
    UserService userService;

    @Test
    void testGetUserById_RetourneUtilisateur() {
        // ARRANGE
        User fakeUser = new User(1L, "Alice", "alice@email.com");
        when(userRepository.findUserById(1L)).thenReturn(fakeUser);

        // ACT
        User result = userService.getUserById(1L);

        // ASSERT
        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Alice", result.getName());

        // VERIFY
        verify(userRepository, times(1)).findUserById(1L);
    }
}