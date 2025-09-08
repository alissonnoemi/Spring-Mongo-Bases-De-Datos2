package com.itsqmet.dto;

import lombok.Data;
import org.bson.types.ObjectId;

@Data
public class NegocioRegistroDTO {
    private ObjectId idNegocio; // ahora como ObjectId

    private String nombreCompleto;
    private String email;
    private String password;
    private String nombreNegocio;
    private String tipoNegocio;
    private String direccion;
    private String telefono;
    private String ruc;

    // campos de plan/pago
    private String plan;
    private String cardNumber;
    private String expiryDate;
    private String cvv;
    private String billingAddress;

    private ObjectId rolId; // <-- agregamos rolId para el binding con Thymeleaf

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getNombreNegocio() {
        return nombreNegocio;
    }

    public void setNombreNegocio(String nombreNegocio) {
        this.nombreNegocio = nombreNegocio;
    }

    public String getTipoNegocio() {
        return tipoNegocio;
    }

    public void setTipoNegocio(String tipoNegocio) {
        this.tipoNegocio = tipoNegocio;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getRuc() {
        return ruc;
    }

    public void setRuc(String ruc) {
        this.ruc = ruc;
    }

    public String getPlan() {
        return plan;
    }

    public void setPlan(String plan) {
        this.plan = plan;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public String getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(String expiryDate) {
        this.expiryDate = expiryDate;
    }

    public String getCvv() {
        return cvv;
    }

    public void setCvv(String cvv) {
        this.cvv = cvv;
    }

    public String getBillingAddress() {
        return billingAddress;
    }

    public void setBillingAddress(String billingAddress) {
        this.billingAddress = billingAddress;
    }

    // getters y setters para idNegocio y rolId
    public ObjectId getIdNegocio() {
        return idNegocio;
    }

    public void setIdNegocio(ObjectId idNegocio) {
        this.idNegocio = idNegocio;
    }

    public ObjectId getRolId() {
        return rolId;
    }

    public void setRolId(ObjectId rolId) {
        this.rolId = rolId;
    }

}

