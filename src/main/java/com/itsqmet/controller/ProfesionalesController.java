package com.itsqmet.controller;

import com.itsqmet.entity.Profesional;
import com.itsqmet.service.NegocioServicio;
import com.itsqmet.service.ProfesionalServicio;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.validation.Valid;
import java.util.List;

@Controller
@RequestMapping("/profesional")
public class ProfesionalesController {

    @Autowired
    private ProfesionalServicio profesionalServicio;

    @Autowired
    private NegocioServicio negocioServicio;

    @GetMapping("/lista")
    public String listarProfesionales(Model model) {
        List<Profesional> profesionales = profesionalServicio.obtenerTodosLosProfesionales();
        model.addAttribute("profesionales", profesionales);
        return "pages/listaProfesionales";
    }

    @GetMapping("/crear")
    public String mostrarFormularioCreacion(Model model) {
        model.addAttribute("profesional", new Profesional());
        model.addAttribute("negocios", negocioServicio.obtenerTodosLosNegocios());
        return "pages/registrarProfesional";
    }

    @PostMapping("/guardar")
    public String guardarProfesional(@Valid @ModelAttribute("profesional") Profesional profesional,
                                     BindingResult result,
                                     RedirectAttributes redirectAttributes,
                                     Model model) {
        if(result.hasErrors()) {
            model.addAttribute("negocios", negocioServicio.obtenerTodosLosNegocios());
            return "pages/registrarProfesional";
        }
        profesionalServicio.guardarProfesional(profesional);
        redirectAttributes.addFlashAttribute("mensajeTipo", "success");
        redirectAttributes.addFlashAttribute("mensajeCuerpo", "Profesional registrado exitosamente");
        return "redirect:/profesional/lista";
    }

    @GetMapping("/editar/{id}")
    public String editarProfesional(@PathVariable("id") String id, Model model, RedirectAttributes redirectAttributes) {
        Profesional profesional = profesionalServicio.obtenerProfesionalPorId(id)
                .orElse(null);
        if(profesional != null) {
            model.addAttribute("profesional", profesional);
            model.addAttribute("negocios", negocioServicio.obtenerTodosLosNegocios());
            return "pages/editarProfesional";
        }
        redirectAttributes.addFlashAttribute("mensajeTipo", "error");
        redirectAttributes.addFlashAttribute("mensajeCuerpo", "Profesional no encontrado");
        return "redirect:/profesional/lista";
    }

    @PostMapping("/actualizar/{id}")
    public String actualizarProfesional(@PathVariable("id") String id,
                                        @Valid @ModelAttribute("profesional") Profesional profesional,
                                        BindingResult result,
                                        RedirectAttributes redirectAttributes,
                                        Model model) {
        if(result.hasErrors()) {
            model.addAttribute("negocios", negocioServicio.obtenerTodosLosNegocios());
            return "pages/editarProfesional";
        }
        profesionalServicio.editarProfesional(id, profesional);
        redirectAttributes.addFlashAttribute("mensajeTipo", "success");
        redirectAttributes.addFlashAttribute("mensajeCuerpo", "Profesional actualizado exitosamente");
        return "redirect:/profesional/lista";
    }

    @PostMapping("/eliminar/{id}")
    public String eliminarProfesional(@PathVariable("id") String id, RedirectAttributes redirectAttributes) {
        profesionalServicio.eliminarProfesional(id);
        redirectAttributes.addFlashAttribute("mensajeTipo", "success");
        redirectAttributes.addFlashAttribute("mensajeCuerpo", "Profesional eliminado exitosamente");
        return "redirect:/profesional/lista";
    }

}
