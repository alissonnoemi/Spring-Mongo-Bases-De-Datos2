package com.itsqmet.service;

import com.itsqmet.entity.Cliente;
import com.itsqmet.repository.clienteRepositorio;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class ClienteServicio {

    @Autowired
    private clienteRepositorio clienteRepositorio;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Transactional
    public Cliente guardarCliente(Cliente cliente) {
        if (cliente.getPassword() != null && !cliente.getPassword().isBlank()) {
            cliente.setPassword(passwordEncoder.encode(cliente.getPassword()));
        }
        if (cliente.getNombreCompleto() == null || cliente.getNombreCompleto().trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del cliente no puede estar vacío.");
        }
        return clienteRepositorio.save(cliente);
    }

    public Optional<Cliente> obtenerClientePorId(String id) {
        return clienteRepositorio.findById(new ObjectId(id));
    }

    public Optional<Cliente> buscarPorEmail(String email){
        return clienteRepositorio.findByEmail(email);
    }

    public List<Cliente> obtenerTodosLosClientes() {
        return clienteRepositorio.findAll();
    }

    public void eliminarCliente(String id) {
        ObjectId objectId = new ObjectId(id);
        if (!clienteRepositorio.existsById(objectId)) {
            throw new IllegalArgumentException("Cliente no encontrado con ID: " + id);
        }
        clienteRepositorio.deleteById(objectId);
    }
}
