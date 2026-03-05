package br.com.fiap.superpowers.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;

@Entity
@Getter
@Table(name = "superpoder")
public class Superpoder {

    @Id
    private Long id;

    private String nome;

    private String descricao;

    @Column(name = "nivel_inutilidade")
    private Integer nivelInutilidade;

}