package app.recuperacion.service;

import app.recuperacion.entity.Credit;

import java.util.List;
import java.util.Optional;

public interface CreditService {

    // Crear o actualizar un crédito
    Credit save(Credit credit);

    // Obtener un crédito por su ID
    Optional<Credit> findById(Long id);

    // Obtener todos los créditos
    List<Credit> findAll();

    // Eliminar un crédito por su ID
    void deleteById(Long id);
}