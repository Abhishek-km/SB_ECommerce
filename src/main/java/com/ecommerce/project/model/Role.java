package com.ecommerce.project.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "roles")
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="role_id")
    private  Integer roleId;

    @ToString.Exclude
    @Column(name = "role_name", length = 20)
    @Enumerated(EnumType.STRING) // In DB enum is persisted as Integer , we want to store it as a String
    private AppRole roleName;


    public Role(AppRole roleName) {
        this.roleName = roleName;
    }
}
