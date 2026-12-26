
package br.com.thiagolopes.controleestudos.service;

import java.util.List;

import org.springframework.stereotype.Service;

import br.com.thiagolopes.controleestudos.exception.EstudoNaoEncontradoException;
import br.com.thiagolopes.controleestudos.model.Estudo;
import br.com.thiagolopes.controleestudos.repository.EstudoRepository;

@Service
public class EstudoService {

    private final EstudoRepository estudoRepository;

    // Injeção de dependência pelo construtor
    public EstudoService(EstudoRepository estudoRepository) {
        this.estudoRepository = estudoRepository;
    }

    // Listar todos os estudos cadastrados
    public List<Estudo> listarTodos() {
        return estudoRepository.findAll();
    }

    // Buscar um estudo pelo identificador
    public Estudo buscarPorId(Long id) {
        return estudoRepository.findById(id)
                .orElseThrow(() -> new EstudoNaoEncontradoException(
                        "Estudo não encontrado com ID: " + id));
    }

    // Cadastrar um novo estudo
    public Estudo salvar(Estudo estudo) {
        return estudoRepository.save(estudo);
    }

    // Excluir um estudo pelo identificador
    public void excluir(Long id) {

        if (!estudoRepository.existsById(id)) {
            throw new EstudoNaoEncontradoException(
                    "Estudo não encontrado com ID: " + id);
        }

        estudoRepository.deleteById(id);
    }
}
