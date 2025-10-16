package com.example.demospring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@SpringBootApplication
public class DemoSpringApplication {
    public static void main(String[] args) {
        SpringApplication.run(DemoSpringApplication.class, args);
    }
}

// Controlador Web (Thymeleaf)
@Controller
@RequestMapping("/usuarios")
class UsuarioWebController {
    private final UsuarioService usuarioService;

    public UsuarioWebController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping({"", "/"})
    public String listar(Model model) {
        model.addAttribute("usuarios", usuarioService.listar());
        return "usuarios";
    }

    @PostMapping("/agregar")
    public String agregar(@RequestParam String nombre, @RequestParam String email) {
        Usuario u = new Usuario();
        u.setNombre(nombre);
        u.setEmail(email);
        usuarioService.guardar(u);
        return "redirect:/usuarios";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        usuarioService.eliminar(id);
        return "redirect:/usuarios";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        Usuario u = usuarioService.buscarPorId(id);
        if (u == null) return "redirect:/usuarios";
        model.addAttribute("usuarios", usuarioService.listar());
        model.addAttribute("usuarioEditar", u);
        return "usuarios";
    }

    @PostMapping("/actualizar")
    public String actualizar(@RequestParam Long id,
                             @RequestParam String nombre,
                             @RequestParam String email) {
        Usuario u = usuarioService.buscarPorId(id);
        if (u != null) {
            u.setNombre(nombre);
            u.setEmail(email);
            usuarioService.guardar(u);
        }
        return "redirect:/usuarios";
    }
}

@Controller
class HomeController {
    @GetMapping("/")
    public String home() {
        return "redirect:/usuarios";
    }
}
