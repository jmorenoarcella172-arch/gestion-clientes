package com.example.demo.service;

import com.example.demo.model.Cliente;
import com.example.demo.repository.ClienteRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ClienteService {

    private final ClienteRepository repository;

    // Inyección por constructor (SOLID - D)
    public ClienteService(ClienteRepository repository) {
        this.repository = repository;
    }

    public List<Cliente> listarTodos() {
        return repository.findAll();
    }

    public Cliente obtenerPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
    }

    public Cliente crear(Cliente cliente) {
        if (repository.findByEmail(cliente.getEmail()).isPresent()) {
            throw new RuntimeException("Ya existe un cliente con ese email");
        }
        return repository.save(cliente);
    }

    public Cliente actualizar(Long id, Cliente datos) {
        Cliente cliente = obtenerPorId(id);
        cliente.setNombre(datos.getNombre());
        cliente.setEmail(datos.getEmail());
        cliente.setTelefono(datos.getTelefono());
        return repository.save(cliente);
    }

    public void eliminar(Long id) {
        obtenerPorId(id); // verifica que existe
        repository.deleteById(id);
    }
}