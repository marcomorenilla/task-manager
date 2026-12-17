package com.mmorenilladev.taskmanager.models;

import java.util.Collection;
import java.util.Collections;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * 
 * Entidad que representa un usuario en la aplicación.
 * 
 * @author Marco Antonio Morenilla
 * @version 1.0
 */

@Entity
@Table(name = "app_user")
public class AppUser implements UserDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "username", nullable = false, unique = true)
    private String username;

    @Column(name = "password", nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(name = "role", nullable = false)
    private Role role;

    /**
     * Constructor vacío
     */
    public AppUser() {
    }

    /**
     * Constructor con parámetros
     * 
     * @param username
     * @param password
     * @param role
     */
    public AppUser(String username, String password, Role role) {
        this.username = username;
        this.password = password;
        this.role = role;
    }

    /**
     * Obtiene el id del usuario
     * 
     * @return el id del usuario
     */
    public Long getId() {
        return id;
    }

    /**
     * Obtiene el nombre de usuario
     * 
     * @return el nombre de usuario
     */
    @Override
    public String getUsername() {
        return username;
    }

    /**
     * Obtiene la contraseña del usuario
     * 
     * @return la contraseña del usuario
     */
    @Override
    public String getPassword() {
        return password;
    }

    /**
     * Obtiene el rol del usuario
     * 
     * @return el rol del usuario
     */
    public Role getRole() {
        return role;
    }

    /**
     * Verifica si la cuenta del usuario no ha expirado
     * 
     * @return true si la cuenta no ha expirado, false en caso contrario
     */
    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    /**
     * Verifica si la cuenta del usuario no está bloqueada
     * 
     * @return true si la cuenta no está bloqueada, false en caso contrario
     */
    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    /**
     * Verifica si las credenciales del usuario no han expirado
     * 
     * @return true si las credenciales no han expirado, false en caso contrario
     */
    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    /**
     * Verifica si el usuario está habilitado
     * 
     * @return true si el usuario está habilitado, false en caso contrario
     */
    @Override
    public boolean isEnabled() {
        return true;
    }

    /**
     * Obtiene las autoridades del usuario
     * 
     * @return las autoridades del usuario
     */
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return Collections.singletonList(
                new SimpleGrantedAuthority("ROLE_" + role.name()));
    }

}