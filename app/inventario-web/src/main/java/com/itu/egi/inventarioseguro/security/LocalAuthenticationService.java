package com.itu.egi.inventarioseguro.security;

import org.springframework.stereotype.Service;
import java.util.Set;

/**
 * Servicio encargado de la autenticación local simplificada de usuarios.
 * Reemplaza la conexión externa a LDAP/Active Directory.
 */
@Service
public class LocalAuthenticationService {

    /**
     * Autentica localmente a un usuario utilizando credenciales fijas simplificadas.
     * Único usuario permitido: admin / admin.
     *
     * @param username Nombre del usuario.
     * @param password Contraseña del usuario.
     * @return Conjunto de grupos a los que pertenece el usuario (ej. Grupo_BD_Laboratorio_A).
     * @throws RuntimeException Si las credenciales no son correctas.
     */
    public Set<String> authenticateAndGetGroups(String username, String password) {
        if ("admin".equals(username) && "admin".equals(password)) {
            // Retorna el grupo que se mapeará al rol de administrador (ROLE_ADMIN / ADMIN)
            return Set.of("Grupo_BD_Laboratorio_A");
        } else {
            throw new RuntimeException("Credenciales incorrectas (solo se permite admin / admin)");
        }
    }
}
