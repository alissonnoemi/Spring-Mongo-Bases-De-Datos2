package com.itsqmet.entity;

import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Document(collection = "roles")
public class Rol {
    @Id
    private ObjectId id;

    private String nombre;

    private List<ObjectId> clientesIds;
    private List<ObjectId> negociosIds;
    private List<ObjectId> adminIds;

    // Getters y Setters
    public ObjectId getId() { return id; }
    public void setId(ObjectId id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public List<ObjectId> getClientesIds() { return clientesIds; }
    public void setClientesIds(List<ObjectId> clientesIds) { this.clientesIds = clientesIds; }

    public List<ObjectId> getNegociosIds() { return negociosIds; }
    public void setNegociosIds(List<ObjectId> negociosIds) { this.negociosIds = negociosIds; }

    public List<ObjectId> getAdminIds() { return adminIds; }
    public void setAdminIds(List<ObjectId> adminIds) { this.adminIds = adminIds; }
}
