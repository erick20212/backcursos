package app.recuperacion.controller;

import app.recuperacion.entity.Credit;
import app.recuperacion.service.CreditService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/credits")
@CrossOrigin(origins = "*")
public class CreditController {

    private final CreditService creditService;

    public CreditController(CreditService creditService) {
        this.creditService = creditService;
    }

    // Crear o actualizar crédito
    @PostMapping
    public Credit crearCredito(@RequestBody Credit credit) {
        return creditService.save(credit);
    }

    // Listar todos los créditos
    @GetMapping
    public List<Credit> listarCreditos() {
        return creditService.findAll();
    }

    // Obtener crédito por ID
    @GetMapping("/{id}")
    public Optional<Credit> obtenerCreditoPorId(@PathVariable Long id) {
        return creditService.findById(id);
    }

    // Actualizar crédito por ID
    @PutMapping("/{id}")
    public Credit actualizarCredito(@PathVariable Long id, @RequestBody Credit credit) {
        credit.setCreditId(id);  // Aseguramos que el ID se mantenga al actualizar
        return creditService.save(credit);
    }

    // Eliminar crédito por ID
    @DeleteMapping("/{id}")
    public void eliminarCredito(@PathVariable Long id) {
        creditService.deleteById(id);
    }
}