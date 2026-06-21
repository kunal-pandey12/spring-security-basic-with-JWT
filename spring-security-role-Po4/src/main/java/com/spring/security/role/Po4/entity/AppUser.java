package com.spring.security.role.Po4.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Entity
@Data
@Getter
@Setter
@Table(name = "users")
public class AppUser {

    @Id
    private String  username;
    private String  password;
    private boolean enabled;

    @ManyToMany(fetch = FetchType.EAGER,cascade = CascadeType.ALL)
    @JoinTable(
            name = "User_roles",
            joinColumns = @JoinColumn(name = "username"),
            inverseJoinColumns=@JoinColumn(name = "role_id")
    )
    private Set<Role>role= new HashSet<>();

}
