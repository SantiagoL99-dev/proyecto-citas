package com.example.proyectocitasmed.controller;

import com.example.proyectocitasmed.model.Paciente;
import com.example.proyectocitasmed.service.PacienteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pacientes")
public class PacienteController {

    private PacienteService service;

    public PacienteController(PacienteService service) {
        this.service = service;
    }

    // 🔹 Crear paciente
    @PostMapping
    public void guardar(@RequestBody Paciente p) {
        service.guardar(p);
    }

    // 🔹 Listar todos
    @GetMapping
    public List<Paciente> listar() {
        return service.listar();
    }

    // 🔹 Buscar por id (IMPORTANTE para evitar error 405)
    @GetMapping("/{id}")
    public Paciente buscarPorId(@PathVariable int id) {
        for (Paciente p : service.listar()) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    // 🔹 Actualizar paciente
    @PutMapping("/{id}")
    public void actualizar(@PathVariable int id, @RequestBody Paciente p) {
        service.actualizar(id, p);
    }

    // 🔹 Marcar como atendido
    @PutMapping("/atender/{id}")
    public void atender(@PathVariable int id) {
        service.atender(id);
    }

    // 🔹 Eliminar paciente
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable int id) {
        service.eliminar(id);
    }
}