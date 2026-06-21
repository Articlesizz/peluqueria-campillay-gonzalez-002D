package peluqueria.servicio_auth;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import peluqueria.servicio_auth.service.JwtService;

import static org.junit.jupiter.api.Assertions.*;

class JwtServiceTest {

    private JwtService jwtService;

    @BeforeEach
    void setUp() {
        jwtService = new JwtService();
    }

    @Test
    void generarToken_retornaCadenaNoVacia() {
        // Act
        String token = jwtService.generarToken("admin", "ADMIN");

        // Assert
        assertNotNull(token);
        assertFalse(token.isBlank());
    }

    @Test
    void generarToken_tieneFormatoJWT() {
        // Act
        String token = jwtService.generarToken("empleado1", "EMPLEADO");

        // Assert — un JWT tiene exactamente 3 partes separadas por punto
        String[] partes = token.split("\\.");
        assertEquals(3, partes.length);
    }

    @Test
    void extraerUsername_retornaUsernameCorrectoDelToken() {
        // Arrange
        String token = jwtService.generarToken("cliente1", "CLIENTE");

        // Act
        String username = jwtService.extraerUsername(token);

        // Assert
        assertEquals("cliente1", username);
    }

    @Test
    void extraerRol_retornaRolCorrectoDelToken() {
        // Arrange
        String token = jwtService.generarToken("admin", "ADMIN");

        // Act
        String rol = jwtService.extraerRol(token);

        // Assert
        assertEquals("ADMIN", rol);
    }

    @Test
    void esTokenValido_tokenRecienGenerado_retornaTrue() {
        // Arrange
        String token = jwtService.generarToken("usuario", "EMPLEADO");

        // Act
        boolean esValido = jwtService.esTokenValido(token);

        // Assert
        assertTrue(esValido);
    }

    @Test
    void esTokenValido_tokenManipulado_retornaFalse() {
        // Arrange
        String tokenInvalido = "esto.no.es.un.token.valido";

        // Act
        boolean esValido = jwtService.esTokenValido(tokenInvalido);

        // Assert
        assertFalse(esValido);
    }

    @Test
    void esTokenValido_tokenVacio_retornaFalse() {
        // Act
        boolean esValido = jwtService.esTokenValido("");

        // Assert
        assertFalse(esValido);
    }
}
