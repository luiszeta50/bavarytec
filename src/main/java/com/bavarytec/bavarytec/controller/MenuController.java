package com.bavarytec.bavarytec.controller;

import com.bavarytec.bavarytec.model.Usuarios;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

// 1. IMPORTA AQUÍ TU CLASE ENTIDAD REAL
// Reemplaza "com.bavarytec.bavarytec.model.Usuario" por el paquete exacto de tu entidad
import com.bavarytec.bavarytec.model.Usuarios;

@Controller
public class MenuController {

    @GetMapping("/")
    public String inicio() {
        return "redirect:/menu";
    }

    @GetMapping("/menu")
    public String mostrarMenu() {
        return "fragments/menu";
    }

    @GetMapping("/view/usuarios/nuevo")
    public String nuevoUsuario(Model model) {
        // 2. CAMBIA "new Object()" por una instancia real de tu clase "Usuario"
        // Mantenemos el nombre "usuarios" en plural porque así lo busca tu archivo HTML
        model.addAttribute("usuarios", new Usuarios());

        return "usuarios/form";
    }
}








