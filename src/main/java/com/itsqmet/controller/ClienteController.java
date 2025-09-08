package com.itsqmet.controller;

import com.itsqmet.entity.Cliente;
import com.itsqmet.service.ClienteServicio;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.validation.Valid;
import java.util.Optional;

@Controller
@RequestMapping("/cliente")
public class ClienteController {

    @Autowired
    private ClienteServicio clienteServicio;

    @GetMapping("/listaClientes")
    public String listarClientes(Model model) {
        model.addAttribute("clientes", clienteServicio.obtenerTodosLosClientes());
        return "pages/listaClientes";
    }

    @GetMapping("/registro")
    public String mostrarFormularioRegistro(Model model) {
        model.addAttribute("cliente", new Cliente());
        return "pages/registrarCliente";
    }

    @PostMapping("/guardar")
    public String guardarCliente(@Valid @ModelAttribute("cliente") Cliente cliente,
                                 BindingResult result,
                                 RedirectAttributes redirectAttributes) {
        if(result.hasErrors()) {
            return "pages/registrarCliente";
        }
        clienteServicio.guardarCliente(cliente);
        redirectAttributes.addFlashAttribute("mensajeTipo", "success");
        redirectAttributes.addFlashAttribute("mensajeCuerpo", "Cliente registrado exitosamente");
        return "redirect:/login";
    }

    @GetMapping("/editar/{id}")
    public String editarCliente(@PathVariable("id") String id, Model model, RedirectAttributes redirectAttributes) {
        Optional<Cliente> cliente = clienteServicio.obtenerClientePorId(id);
        if(cliente.isPresent()) {
            model.addAttribute("cliente", cliente.get());
            return "pages/editarCliente";
        }
        redirectAttributes.addFlashAttribute("mensajeTipo", "error");
        redirectAttributes.addFlashAttribute("mensajeCuerpo", "Cliente no encontrado");
        return "redirect:/cliente/listaClientes";
    }

    @PostMapping("/actualizar/{id}")
    public String actualizarCliente(@PathVariable("id") String id,
                                    @Valid @ModelAttribute("cliente") Cliente cliente,
                                    BindingResult result,
                                    RedirectAttributes redirectAttributes) {
        if(result.hasErrors()) {
            return "pages/editarCliente";
        }
        cliente.setId(new ObjectId(id));
        clienteServicio.guardarCliente(cliente);
        redirectAttributes.addFlashAttribute("mensajeTipo", "success");
        redirectAttributes.addFlashAttribute("mensajeCuerpo", "Cliente actualizado exitosamente");
        return "redirect:/cliente/listaClientes";
    }

    @PostMapping("/eliminar/{id}")
    public String eliminarCliente(@PathVariable("id") String id, RedirectAttributes redirectAttributes) {
        clienteServicio.eliminarCliente(id);
        redirectAttributes.addFlashAttribute("mensajeTipo", "success");
        redirectAttributes.addFlashAttribute("mensajeCuerpo", "Cliente eliminado exitosamente");
        return "redirect:/cliente/listaClientes";
    }
}
