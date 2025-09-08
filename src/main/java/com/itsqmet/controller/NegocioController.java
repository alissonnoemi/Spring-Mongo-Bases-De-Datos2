package com.itsqmet.controller;

import com.itsqmet.entity.Negocio;
import com.itsqmet.service.NegocioServicio;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/negocio")
public class NegocioController {

    @Autowired
    private NegocioServicio negocioServicio;

    @GetMapping("/dashboard")
    public String dashboard() {
        return "pages/dashboardNegocio";
    }

    @GetMapping("/lista")
    public String listaNegocios(Model model) {
        List<Negocio> negocios = negocioServicio.obtenerTodosLosNegocios();
        model.addAttribute("negocios", negocios);
        return "pages/listaNegocios";
    }

    @GetMapping("/registro")
    public String mostrarFormularioRegistro(Model model) {
        model.addAttribute("negocio", new Negocio());
        return "pages/registrarNegocio";
    }

    @PostMapping("/guardar")
    public String guardarNegocio(@Valid @ModelAttribute("negocio") Negocio negocio,
                                 BindingResult result,
                                 RedirectAttributes redirectAttributes) {
        if(result.hasErrors()) {
            return "pages/registrarNegocio";
        }
        negocioServicio.guardarNegocio(negocio);
        redirectAttributes.addFlashAttribute("mensajeTipo", "success");
        redirectAttributes.addFlashAttribute("mensajeCuerpo", "Negocio registrado exitosamente");
        return "redirect:/login";
    }

    @GetMapping("/editar/{id}")
    public String editarNegocio(@PathVariable("id") String id, Model model, RedirectAttributes redirectAttributes) {
        Optional<Negocio> negocio = negocioServicio.obtenerNegocioPorId(id);
        if(negocio.isPresent()) {
            model.addAttribute("negocio", negocio.get());
            return "pages/editarNegocio";
        }
        redirectAttributes.addFlashAttribute("mensajeTipo", "error");
        redirectAttributes.addFlashAttribute("mensajeCuerpo", "Negocio no encontrado");
        return "redirect:/negocio/lista";
    }

    @PostMapping("/actualizar/{id}")
    public String actualizarNegocio(@PathVariable("id") String id,
                                    @Valid @ModelAttribute("negocio") Negocio negocio,
                                    BindingResult result,
                                    RedirectAttributes redirectAttributes) {
        if(result.hasErrors()) {
            return "pages/editarNegocio";
        }
        negocio.setId(new ObjectId(id));
        negocioServicio.guardarNegocio(negocio);
        redirectAttributes.addFlashAttribute("mensajeTipo", "success");
        redirectAttributes.addFlashAttribute("mensajeCuerpo", "Negocio actualizado exitosamente");
        return "redirect:/negocio/lista";
    }

    @PostMapping("/eliminar/{id}")
    public String eliminarNegocio(@PathVariable("id") String id, RedirectAttributes redirectAttributes) {
        negocioServicio.eliminarNegocio(id);
        redirectAttributes.addFlashAttribute("mensajeTipo", "success");
        redirectAttributes.addFlashAttribute("mensajeCuerpo", "Negocio eliminado exitosamente");
        return "redirect:/negocio/lista";
    }
}
