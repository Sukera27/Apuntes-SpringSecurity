package com.example.Authentication.security.controller.converter;

import org.springframework.stereotype.Component;

import com.example.Authentication.persistance.model.User;
import com.example.Authentication.security.controller.dto.LoginRequestDTO;
import com.example.Authentication.security.controller.dto.RegisterRequestDTO;
import com.example.Authentication.security.controller.dto.UserDTO;

@Component
public class UserConverter {
    /**
     * Convierte una entidad User del dominio a su correspondiente DTO de 
     * respuesta (UserDTO).
     * 
     * Este método es útil para enviar datos del usuario al cliente, 
     * excluyendo información sensible como la contraseña.
     *
     * @param user La entidad User a convertir.
     * @return UserDTO que contiene los datos visibles del usuario.
     */
    public UserDTO toDto(User user) {
        UserDTO dto = new UserDTO();
        dto.setUserId(user.getUserId());
        dto.setUsername(user.getUsername());
        dto.setEmail(user.getEmail());
        dto.setDescription(user.getDescription());
        dto.setCreateDate(user.getCreateDate());
        return dto; 
    }

    /**
     * Convierte un DTO de solicitud de inicio de sesión (LoginRequestDTO) 
     * a una entidad User.
     * 
     * Solo mapea los campos necesarios para la autenticación: 
     * nombre de usuario y contraseña.
     * 
     * @param request El DTO de la solicitud de login.
     * @return Una entidad User con el nombre de usuario y la contraseña.
     */
    public User loginToEntity(LoginRequestDTO request) {
        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(request.getPassword());
        return user;
    }

    /**
     * Convierte un DTO de solicitud de registro (RegisterRequestDTO) 
     * a una entidad User.
     * 
     * Mapea todos los campos necesarios para crear un nuevo registro 
     * de usuario en la base de datos.
     * 
     * @param request El DTO de la solicitud de registro.
     * @return Una entidad User con los datos proporcionados para el registro.
     */
    public User registerToEntity(RegisterRequestDTO request) {
        User user = new User();
        user.setUsername(request.getUsername()); 
        user.setPassword(request.getPassword());
        user.setEmail(request.getEmail());
        user.setDescription(request.getDescription());
        return user;
    }
}
