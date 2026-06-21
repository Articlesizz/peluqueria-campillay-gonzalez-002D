package peluqueria.servicio_auth;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import peluqueria.servicio_auth.dto.LoginRequest;
import peluqueria.servicio_auth.dto.LoginResponse;
import peluqueria.servicio_auth.dto.RegisterRequest;
import peluqueria.servicio_auth.model.Usuario;
import peluqueria.servicio_auth.repository.UsuarioRepository;
import peluqueria.servicio_auth.service.AuthService;
import peluqueria.servicio_auth.service.JwtService;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private JwtService jwtService;

    @InjectMocks
    private AuthService authService;

    @Test
    void login_credencialesValidas_retornaLoginResponseConToken() {
        // Arrange
        Usuario usuario = new Usuario();
        usuario.setUsername("admin");
        usuario.setPassword("$2a$encoded");
        usuario.setRol("ADMIN");

        LoginRequest request = new LoginRequest("admin", "admin123");

        when(usuarioRepository.findByUsername("admin")).thenReturn(Optional.of(usuario));
        when(passwordEncoder.matches("admin123", "$2a$encoded")).thenReturn(true);
        when(jwtService.generarToken("admin", "ADMIN")).thenReturn("token.jwt.generado");

        // Act
        LoginResponse response = authService.login(request);

        // Assert
        assertNotNull(response);
        assertEquals("token.jwt.generado", response.getToken());
        assertEquals("admin", response.getUsername());
        assertEquals("ADMIN", response.getRol());
        verify(jwtService, times(1)).generarToken("admin", "ADMIN");
    }

    @Test
    void login_usuarioNoExistente_lanzaRuntimeException() {
        // Arrange
        LoginRequest request = new LoginRequest("noexiste", "pass");
        when(usuarioRepository.findByUsername("noexiste")).thenReturn(Optional.empty());

        // Act & Assert
        RuntimeException ex = assertThrows(RuntimeException.class,
                () -> authService.login(request));
        assertTrue(ex.getMessage().contains("noexiste"));
        verify(jwtService, never()).generarToken(anyString(), anyString());
    }

    @Test
    void login_contrasenaIncorrecta_lanzaRuntimeException() {
        // Arrange
        Usuario usuario = new Usuario();
        usuario.setUsername("admin");
        usuario.setPassword("$2a$encoded");
        usuario.setRol("ADMIN");

        LoginRequest request = new LoginRequest("admin", "wrongpass");

        when(usuarioRepository.findByUsername("admin")).thenReturn(Optional.of(usuario));
        when(passwordEncoder.matches("wrongpass", "$2a$encoded")).thenReturn(false);

        // Act & Assert
        RuntimeException ex = assertThrows(RuntimeException.class,
                () -> authService.login(request));
        assertTrue(ex.getMessage().toLowerCase().contains("contrase"));
        verify(jwtService, never()).generarToken(anyString(), anyString());
    }

    @Test
    void registrar_usuarioNuevo_guardaConPasswordEncriptadoYRolCLIENTE() {
        // Arrange
        RegisterRequest request = new RegisterRequest("nuevo_usuario", "pass123", null);

        when(usuarioRepository.findByUsername("nuevo_usuario")).thenReturn(Optional.empty());
        when(passwordEncoder.encode("pass123")).thenReturn("$2a$hash");
        when(usuarioRepository.save(any(Usuario.class))).thenAnswer(inv -> inv.getArgument(0));

        // Act
        String resultado = authService.registrar(request);

        // Assert
        assertEquals("Usuario registrado correctamente con rol: CLIENTE", resultado);
        verify(passwordEncoder, times(1)).encode("pass123");
        verify(usuarioRepository, times(1)).save(argThat(u ->
                "nuevo_usuario".equals(u.getUsername())
                && "$2a$hash".equals(u.getPassword())
                && "CLIENTE".equals(u.getRol())
        ));
    }

    @Test
    void registrar_usuarioYaExistente_lanzaRuntimeException() {
        // Arrange
        RegisterRequest request = new RegisterRequest("admin", "pass123", "ADMIN");
        Usuario existente = new Usuario(1L, "admin", "$2a$hash", "ADMIN");

        when(usuarioRepository.findByUsername("admin")).thenReturn(Optional.of(existente));

        // Act & Assert
        RuntimeException ex = assertThrows(RuntimeException.class,
                () -> authService.registrar(request));
        assertTrue(ex.getMessage().contains("admin"));
        verify(usuarioRepository, never()).save(any());
    }

    @Test
    void registrar_conRolEspecificado_guardaConRolCorrecto() {
        // Arrange
        RegisterRequest request = new RegisterRequest("empleado1", "pass123", "EMPLEADO");

        when(usuarioRepository.findByUsername("empleado1")).thenReturn(Optional.empty());
        when(passwordEncoder.encode("pass123")).thenReturn("$2a$hash");
        when(usuarioRepository.save(any(Usuario.class))).thenAnswer(inv -> inv.getArgument(0));

        // Act
        String resultado = authService.registrar(request);

        // Assert
        assertEquals("Usuario registrado correctamente con rol: EMPLEADO", resultado);
        verify(usuarioRepository, times(1)).save(argThat(u -> "EMPLEADO".equals(u.getRol())));
    }
}
