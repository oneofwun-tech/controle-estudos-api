
package br.com.thiagolopes.controleestudos.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "estudos")
public class Estudo {

    // Identificador único do estudo
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // O título não pode ser vazio e deve respeitar o limite do banco
    @NotBlank(message = "O título é obrigatório.")
    @Size(max = 100, message = "O título deve ter no máximo 100 caracteres.")
    @Column(nullable = false, length = 100)
    private String titulo;

    // A tecnologia também é obrigatória.
    @NotBlank(message = "A tecnologia é obrigatória.")
    @Size(max = 50, message = "A tecnologia deve ter no máximo 50 caracteres.")
    @Column(nullable = false, length = 50)
    private String tecnologia;

    // Data em que o estudo foi realizado
    private LocalDate dataEstudo;

    // Tempo dedicado ao estudo, em minutos
    @Positive(message = "A duração deve ser maior que zero.")
    private Integer duracaoMinutos;

    // Construtor exigido pelo JPA
    protected Estudo() {
    }

    // Construtor para criar novos estudos
    public Estudo(String titulo, String tecnologia,
            LocalDate dataEstudo, Integer duracaoMinutos) {
        this.titulo = titulo;
        this.tecnologia = tecnologia;
        this.dataEstudo = dataEstudo;
        this.duracaoMinutos = duracaoMinutos;
    }

    public Long getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getTecnologia() {
        return tecnologia;
    }

    public void setTecnologia(String tecnologia) {
        this.tecnologia = tecnologia;
    }

    public LocalDate getDataEstudo() {
        return dataEstudo;
    }

    public void setDataEstudo(LocalDate dataEstudo) {
        this.dataEstudo = dataEstudo;
    }

    public Integer getDuracaoMinutos() {
        return duracaoMinutos;
    }

    public void setDuracaoMinutos(Integer duracaoMinutos) {
        this.duracaoMinutos = duracaoMinutos;
    }
}
