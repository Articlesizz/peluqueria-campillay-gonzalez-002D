package peluqueria.servicio_auth.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import peluqueria.servicio_auth.dto.LoginRequest;
import peluqueria.servicio_auth.dto.LoginResponse;
import peluqueria.servicio_auth.dto.RegisterRequest;
import peluqueria.servicio_auth.service.AuthService;

@RestController
@RequestMapping("/auth")
@Tag(name = "Autenticacion", description = "Endpoints de login y registro de usuarios")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/login")
    @Operation(summary = "Iniciar sesion", description = "Recibe username y password, retorna un token JWT")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }

    @PostMapping("/register")
    @Operation(summary = "Registrar usuario", description = "Crea un nuevo usuario con rol ADMIN, EMPLEADO o CLIENTE")
    public ResponseEntity<String> registrar(@Valid @RequestBody RegisterRequest request) {
        return ResponseEntity.ok(authService.registrar(request));
    }
}
