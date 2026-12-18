package com.example.apibase.item.domain.Item;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

/**
 * Entidade de exemplo. Copie este pacote (item) como modelo
 * para criar suas proprias entidades.
 */
@Entity
@Getter
@Setter
public class Item {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String nome;

    private String descricao;

    public Item() {
    }

    public Item(String nome, String descricao) {
        this.nome = nome;
        this.descricao = descricao;
    }
}
