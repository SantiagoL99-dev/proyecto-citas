package com.example.proyectocitasmed.repository;

import com.example.proyectocitasmed.model.Paciente;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class PacienteRepository {

    private List<Paciente> lista = new ArrayList<>();

    public void guardar(Paciente p) {
        lista.add(p);
    }

    public List<Paciente> listar() {
        return lista;
    }

    public Paciente buscar(int id) {
        for (Paciente p : lista) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    public void eliminar(int id) {
        lista.removeIf(p -> p.getId() == id);
    }
}