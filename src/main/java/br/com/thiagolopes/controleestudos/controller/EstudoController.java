
package br.com.thiagolopes.controleestudos.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.thiagolopes.controleestudos.model.Estudo;
import br.com.thiagolopes.controleestudos.service.EstudoService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/estudos")
public class EstudoController {

    private final EstudoService estudoService;

    // Injeção de dependência pelo construtor
    public EstudoController(EstudoService estudoService) {
        this.estudoService = estudoService;
    }

    // Cadastrar um novo estudo
    @PostMapping
    public ResponseEntity<Estudo> cadastrar(@Valid @RequestBody Estudo estudo) {

        Estudo estudoSalvo = estudoService.salvar(estudo);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(estudoSalvo);
    }

    // Listar todos os estudos
    @GetMapping
    public ResponseEntity<List<Estudo>> listarTodos() {

        List<Estudo> estudos = estudoService.listarTodos();

        return ResponseEntity.ok(estudos);
    }

    // Buscar estudo pelo ID
    @GetMapping("/{id}")
    public ResponseEntity<Estudo> buscarPorId(@PathVariable Long id) {

        Estudo estudo = estudoService.buscarPorId(id);

        return ResponseEntity.ok(estudo);
    }

    // Excluir estudo pelo ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {

        estudoService.excluir(id);

        return ResponseEntity.noContent().build();
    }
}
