package com.itsqmet.controller;

import com.itsqmet.entity.Citas;
import com.itsqmet.service.CitasServicio;
import com.itsqmet.service.ClienteServicio;
import com.itsqmet.service.NegocioServicio;
import com.itsqmet.service.ProfesionalServicio;
import com.itsqmet.service.ServicioServicio;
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
@RequestMapping("/cita")
public class CitasController {

    @Autowired
    private CitasServicio citasServicio;

    @Autowired
    private ClienteServicio clienteServicio;

    @Autowired
    private ProfesionalServicio profesionalServicio;

    @Autowired
    private ServicioServicio servicioServicio;

    @Autowired
    private NegocioServicio negocioServicio;

    @GetMapping("/lista")
    public String listarCitas(Model model) {
        List<Citas> citas = citasServicio.obtenerTodasLasCitas();
        model.addAttribute("citas", citas);
        return "pages/listaCitas";
    }

    @GetMapping("/crear")
    public String mostrarFormularioCita(Model model) {
        model.addAttribute("cita", new Citas());
        model.addAttribute("clientes", clienteServicio.obtenerTodosLosClientes());
        model.addAttribute("profesionales", profesionalServicio.obtenerTodosLosProfesionales());
        model.addAttribute("servicios", servicioServicio.obtenerTodosLosServicios());
        model.addAttribute("negocios", negocioServicio.obtenerTodosLosNegocios());
        return "pages/registrarCita";
    }

    @PostMapping("/guardar")
    public String guardarCita(@Valid @ModelAttribute("cita") Citas cita,
                              BindingResult result,
                              RedirectAttributes redirectAttributes,
                              Model model) {
        if(result.hasErrors()) {
            model.addAttribute("clientes", clienteServicio.obtenerTodosLosClientes());
            model.addAttribute("profesionales", profesionalServicio.obtenerTodosLosProfesionales());
            model.addAttribute("servicios", servicioServicio.obtenerTodosLosServicios());
            model.addAttribute("negocios", negocioServicio.obtenerTodosLosNegocios());
            return "pages/registrarCita";
        }
        try {
            citasServicio.agendarNuevaCita(cita);
            redirectAttributes.addFlashAttribute("mensajeTipo", "success");
            redirectAttributes.addFlashAttribute("mensajeCuerpo", "Cita agendada exitosamente");
        } catch(Exception e) {
            redirectAttributes.addFlashAttribute("mensajeTipo", "error");
            redirectAttributes.addFlashAttribute("mensajeCuerpo", e.getMessage());
        }
        return "redirect:/cita/lista";
    }

    @GetMapping("/editar/{id}")
    public String editarCita(@PathVariable("id") String id, Model model, RedirectAttributes redirectAttributes) {
        Citas cita = citasServicio.buscarCitaPorId(new ObjectId(id)).orElse(null);
        if(cita != null) {
            model.addAttribute("cita", cita);
            model.addAttribute("clientes", clienteServicio.obtenerTodosLosClientes());
            model.addAttribute("profesionales", profesionalServicio.obtenerTodosLosProfesionales());
            model.addAttribute("servicios", servicioServicio.obtenerTodosLosServicios());
            model.addAttribute("negocios", negocioServicio.obtenerTodosLosNegocios());
            return "pages/editarCita";
        }
        redirectAttributes.addFlashAttribute("mensajeTipo", "error");
        redirectAttributes.addFlashAttribute("mensajeCuerpo", "Cita no encontrada");
        return "redirect:/cita/lista";
    }

    @PostMapping("/actualizar/{id}")
    public String actualizarCita(@PathVariable("id") String id,
                                 @Valid @ModelAttribute("cita") Citas cita,
                                 BindingResult result,
                                 RedirectAttributes redirectAttributes,
                                 Model model) {
        if(result.hasErrors()) {
            model.addAttribute("clientes", clienteServicio.obtenerTodosLosClientes());
            model.addAttribute("profesionales", profesionalServicio.obtenerTodosLosProfesionales());
            model.addAttribute("servicios", servicioServicio.obtenerTodosLosServicios());
            model.addAttribute("negocios", negocioServicio.obtenerTodosLosNegocios());
            return "pages/editarCita";
        }
        try {
            citasServicio.actualizarCita(new ObjectId(id), cita);
            redirectAttributes.addFlashAttribute("mensajeTipo", "success");
            redirectAttributes.addFlashAttribute("mensajeCuerpo", "Cita actualizada exitosamente");
        } catch(Exception e) {
            redirectAttributes.addFlashAttribute("mensajeTipo", "error");
            redirectAttributes.addFlashAttribute("mensajeCuerpo", e.getMessage());
        }
        return "redirect:/cita/lista";
    }

    @PostMapping("/eliminar/{id}")
    public String eliminarCita(@PathVariable("id") String id, RedirectAttributes redirectAttributes) {
        citasServicio.eliminarCita(new ObjectId(id));
        redirectAttributes.addFlashAttribute("mensajeTipo", "success");
        redirectAttributes.addFlashAttribute("mensajeCuerpo", "Cita eliminada exitosamente");
        return "redirect:/cita/lista";
    }
}
