package ec.edu.itsqmet.registro.controller;

import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class SaludoController {

    @GetMapping("/hola")
    public String hola(@RequestParam(defaultValue = "estudiante") String nombre) {
        System.out.println("Petición recibida en /api/hola con nombre=" + nombre);
        return "Hola, " + nombre + ". Bienvenido a Spring Boot.";
    }

    @GetMapping("/curso/{nivel}")
    public Map<String, Object> curso(@PathVariable int nivel) {
        return Map.of(
                "nivel", nivel,
                "asignatura", "Lenguajes de Programación 3",
                "fecha", LocalDateTime.now().toString()
        );
    }

    @GetMapping("/carreras")
    public List<String> carreras() {
        return List.of("Desarrollo de Software", "Redes y Telecomunicaciones", "Enfermería");
    }
}
