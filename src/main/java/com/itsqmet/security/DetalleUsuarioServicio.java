package com.itsqmet.security;

import com.itsqmet.entity.Admin;
import com.itsqmet.entity.Cliente;
import com.itsqmet.entity.Negocio;
import com.itsqmet.entity.Rol;
import com.itsqmet.repository.AdminRepositorio;
import com.itsqmet.repository.clienteRepositorio;
import com.itsqmet.repository.negocioRepositorio;
import com.itsqmet.repository.RolRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class DetalleUsuarioServicio implements UserDetailsService {

    @Autowired
    private clienteRepositorio clienteRepositorio;

    @Autowired
    private negocioRepositorio negocioRepositorio;

    @Autowired
    private AdminRepositorio adminRepositorio;

    @Autowired
    private RolRepository rolRepositorio;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        // Buscar Admin
        Optional<Admin> admin = adminRepositorio.findByEmail(email);
        if(admin.isPresent()) {
            Admin a = admin.get();
            List<SimpleGrantedAuthority> roles = obtenerRoles(a.getRolId());
            return new User(a.getEmail(), a.getPassword(), roles);
        }

        // Buscar Negocio
        Optional<Negocio> negocio = negocioRepositorio.findByEmail(email);
        if(negocio.isPresent()) {
            Negocio n = negocio.get();
            List<SimpleGrantedAuthority> roles = obtenerRoles(n.getRolId());
            return new User(n.getEmail(), n.getPassword(), roles);
        }

        // Buscar Cliente
        Optional<Cliente> cliente = clienteRepositorio.findByEmail(email);
        if(cliente.isPresent()) {
            Cliente c = cliente.get();
            List<SimpleGrantedAuthority> roles = obtenerRoles(c.getRolId());
            return new User(c.getEmail(), c.getPassword(), roles);
        }

        throw new UsernameNotFoundException("Usuario no encontrado: " + email);
    }

    // Obtiene los roles desde la colección 'roles'
    private List<SimpleGrantedAuthority> obtenerRoles(ObjectId rolId) {
        if (rolId == null) {
            return Collections.emptyList();
        }
        Optional<Rol> rol = rolRepositorio.findById(rolId);
        if (rol.isEmpty()) {
            return Collections.emptyList();
        }
        return Collections.singletonList(
                new SimpleGrantedAuthority("ROLE_" + rol.get().getNombre().toUpperCase())
        );
    }
}
