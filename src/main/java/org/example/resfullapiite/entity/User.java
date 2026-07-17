package org.example.resfullapiite.entity;


import jakarta.persistence.*;
import lombok.*;

@Data
@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String email;
    private String password;
    private String username;

    @Column(unique = true, nullable = false)
    private String keycloakId;
    @OneToOne(mappedBy ="user", cascade = CascadeType.ALL)
    private Profile profile;
}
