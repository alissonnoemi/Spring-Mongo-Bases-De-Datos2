package com.itsqmet.controller;

import com.itsqmet.entity.Servicio;
import com.itsqmet.service.NegocioServicio;
import com.itsqmet.service.ServicioServicio;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/servicio")
public class ServicioController {

    @Autowired
    private ServicioServicio servicioServicio;

    @Autowired
    private NegocioServicio negocioServicio;

    @GetMapping("/lista")
    public String listarServicios(Model model) {
        model.addAttribute("servicios", servicioServicio.obtenerTodosLosServicios());
        return "pages/listaServicios";
    }

    @GetMapping("/crear")
    public String crearFormulario(Model model) {
        model.addAttribute("servicio", new Servicio());
        model.addAttribute("negocios", negocioServicio.obtenerTodosLosNegocios());
        return "pages/registrarServicios";
    }

    @PostMapping("/guardar")
    public String guardarServicio(@Valid @ModelAttribute("servicio") Servicio servicio,
                                  BindingResult result,
                                  RedirectAttributes redirectAttributes,
                                  Model model) {
        if(result.hasErrors()) {
            model.addAttribute("negocios", negocioServicio.obtenerTodosLosNegocios());
            return "pages/registrarServicios";
        }
        servicioServicio.guardarServicio(servicio);
        redirectAttributes.addFlashAttribute("mensajeTipo", "success");
        redirectAttributes.addFlashAttribute("mensajeCuerpo", "Servicio guardado exitosamente");
        return "redirect:/servicio/lista";
    }

    @GetMapping("/editar/{id}")
    public String editarServicio(@PathVariable("id") String id, Model model, RedirectAttributes redirectAttributes) {
        Servicio servicio = servicioServicio.obtenerServicioPorId(id);
        if(servicio != null) {
            model.addAttribute("servicio", servicio);
            model.addAttribute("negocios", negocioServicio.obtenerTodosLosNegocios());
            return "pages/registrarServicios";
        }
        redirectAttributes.addFlashAttribute("mensajeTipo", "error");
        redirectAttributes.addFlashAttribute("mensajeCuerpo", "Servicio no encontrado");
        return "redirect:/servicio/lista";
    }

    @PostMapping("/actualizar/{id}")
    public String actualizarServicio(@PathVariable("id") String id,
                                     @Valid @ModelAttribute("servicio") Servicio servicio,
                                     BindingResult result,
                                     RedirectAttributes redirectAttributes,
                                     Model model) {
        if(result.hasErrors()) {
            model.addAttribute("negocios", negocioServicio.obtenerTodosLosNegocios());
            return "pages/registrarServicios";
        }
        servicioServicio.actualizarServicio(id, servicio);
        redirectAttributes.addFlashAttribute("mensajeTipo", "success");
        redirectAttributes.addFlashAttribute("mensajeCuerpo", "Servicio actualizado exitosamente");
        return "redirect:/servicio/lista";
    }

    @PostMapping("/eliminar/{id}")
    public String eliminarServicio(@PathVariable("id") String id, RedirectAttributes redirectAttributes) {
        servicioServicio.eliminarServicio(id);
        redirectAttributes.addFlashAttribute("mensajeTipo", "success");
        redirectAttributes.addFlashAttribute("mensajeCuerpo", "Servicio eliminado exitosamente");
        return "redirect:/servicio/lista";
    }
}
