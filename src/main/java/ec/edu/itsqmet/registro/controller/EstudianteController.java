package ec.edu.itsqmet.registro.controller;

import ec.edu.itsqmet.registro.model.Estudiante;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class EstudianteController {

    @ModelAttribute("carreras")
    public List<String> carreras() {
        return List.of("Desarrollo de Software", "Redes y Telecomunicaciones",
                       "Enfermería", "Marketing Digital");
    }

    @GetMapping("/")
    public String inicio() {
        return "redirect:/registro";
    }

    @GetMapping("/registro")
    public String mostrarFormulario(Model model) {
        System.out.println("GET /registro: se envía el formulario vacío");
        model.addAttribute("estudiante", new Estudiante());
        return "formulario";
    }

    @PostMapping("/registro")
    public String procesarFormulario(@Valid @ModelAttribute("estudiante") Estudiante estudiante,
                                     BindingResult resultado,
                                     Model model) {
        System.out.println("POST /registro: errores encontrados = " + resultado.getErrorCount());

        if (resultado.hasErrors()) {
            return "formulario";
        }

        model.addAttribute("mensaje", "Registro exitoso");
        return "resultado";
    }
}
