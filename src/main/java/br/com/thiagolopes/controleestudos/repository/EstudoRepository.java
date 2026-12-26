package br.com.thiagolopes.controleestudos.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.thiagolopes.controleestudos.model.Estudo;

// Interface responsável pelo acesso aos dados da entidade Estudo
public interface EstudoRepository extends JpaRepository<Estudo, Long> {

}
