package com.itsqmet.entity;

import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.index.Indexed;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Document(collection = "admins")
public class Admin {
    @Id
    private ObjectId id;

    @Email
    @Indexed(unique = true)
    private String email;

    @NotBlank
    private String password;

    private ObjectId rolId;

    // Getters y Setters
    public ObjectId getId() { return id; }
    public void setId(ObjectId id) { this.id = id; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public ObjectId getRolId() { return rolId; }
    public void setRolId(ObjectId rolId) { this.rolId = rolId; }
}
