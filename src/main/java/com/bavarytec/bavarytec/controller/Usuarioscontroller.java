package com.bavarytec.bavarytec.controller;

import com.bavarytec.bavarytec.model.Usuarios;
import com.bavarytec.bavarytec.repository.Usuariosrepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
public class Usuarioscontroller
{
@Autowired
private Usuariosrepository usuariosRepository;

    @GetMapping
    public List<Usuarios> getAll()
    {
return usuariosRepository.findAll();
    }

    @GetMapping("/{id}")
    public Usuarios getById(@PathVariable Long id)
    {
        return usuariosRepository.findById(id).orElse(null);

    }

    @PostMapping
    public Usuarios create(@RequestBody Usuarios usuarios)
    {
        return usuariosRepository.save(usuarios);
    }

    @PutMapping("/{id}")
    public Usuarios update(@PathVariable Long id, @RequestBody Usuarios usuarios) {
        usuarios.setId_usuario(id);
        return usuariosRepository.save(usuarios);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        usuariosRepository.deleteById(id);
    }


}


