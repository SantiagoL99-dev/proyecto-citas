package com.example.proyectocitasmed.service;

import com.example.proyectocitasmed.model.Paciente;
import com.example.proyectocitasmed.repository.PacienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PacienteService {

    private PacienteRepository repo;

    public PacienteService(PacienteRepository repo) {
        this.repo = repo;
    }

    public void guardar(Paciente p) {
        repo.guardar(p);
    }

    public List<Paciente> listar() {
        return repo.listar();
    }

    public void actualizar(int id, Paciente nuevo) {
        Paciente p = repo.buscar(id);
        if (p != null) {
            p.setNombre(nuevo.getNombre());
            p.setEdad(nuevo.getEdad());
            p.setDiagnostico(nuevo.getDiagnostico());
        }
    }

    public void atender(int id) {
        Paciente p = repo.buscar(id);
        if (p != null) {
            p.setAtendido(true);
        }
    }

    public void eliminar(int id) {
        repo.eliminar(id);
    }
}