package com.bavarytec.bavarytec.view;

import com.bavarytec.bavarytec.model.Usuarios;
import com.bavarytec.bavarytec.repository.Usuariosrepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class Usuariosview
{
    @Autowired
    private Usuariosrepository Usuariosrepository;

    @GetMapping("/view/usuarios")
    public String lista(Model model)
    {
        model.addAttribute("usuarios", Usuariosrepository.findAll());
        return "usuarios/lista";
    }

    @GetMapping("/view/usuarios/form")
    public String form(Model model)
    {
        model.addAttribute("usuarios", new Usuarios());
        return "usuarios/form";
    }

    // creacion de datos

    @PostMapping("/view/usuarios/save")
    public String save(@ModelAttribute Usuarios usuarios, RedirectAttributes ra)
    {
        Usuariosrepository.save(usuarios);
        ra.addFlashAttribute("message", "Usuario creado con exito");
        return "redirect:/view/usuarios";
    }

    @GetMapping("/view/usuarios/update/{id}")
    public String update(@PathVariable Long id, Model model)
    {
        Usuarios usuarios = Usuariosrepository.findById(id).orElse(null);
        model.addAttribute("usuarios", usuarios);
        return "usuarios/form";
    }

    @PostMapping("/view/usuarios/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes ra)
    {
        Usuariosrepository.deleteById(id);
        ra.addFlashAttribute("message", "Usuario eliminado con exito");
        return "redirect:/view/usuarios";


    }

}
