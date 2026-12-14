package io.github.luciapestana.eventosapi.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "usuario")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(nullable = false, unique = true, length = 150)
    private String email;

    @Column(length = 255)
    private String password;

    @Column(unique = true, length = 255)
    private String googleId;

    @Column(length = 100)
    private String tokenRecuperacion;

    private LocalDateTime tokenCaducidad;

    @Column(length = 255)
    private String tokenMovil;

    @ManyToOne(optional = false)
    @JoinColumn(name = "rol_id", nullable = false)
    private Rol rol;

    public Integer getId() { return id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getGoogleId() { return googleId; }
    public void setGoogleId(String googleId) { this.googleId = googleId; }

    public String getTokenRecuperacion() { return tokenRecuperacion; }
    public void setTokenRecuperacion(String tokenRecuperacion) { this.tokenRecuperacion = tokenRecuperacion; }

    public LocalDateTime getTokenCaducidad() { return tokenCaducidad; }
    public void setTokenCaducidad(LocalDateTime tokenCaducidad) { this.tokenCaducidad = tokenCaducidad; }

    public String getTokenMovil() { return tokenMovil; }
    public void setTokenMovil(String tokenMovil) { this.tokenMovil = tokenMovil; }

    public Rol getRol() { return rol; }
    public void setRol(Rol rol) { this.rol = rol; }
}
