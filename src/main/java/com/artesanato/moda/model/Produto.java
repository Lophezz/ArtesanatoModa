package com.artesanato.moda.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank; 
import jakarta.validation.constraints.Positive; 
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "tb_produtos")
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O nome do produto é obrigatório.")
    @Size(min = 3, max = 100, message = "O nome do produto deve ter entre 3 e 100 caracteres.")
    private String nomeProduto;

    @Size(max = 1000, message = "A descrição não pode exceder 1000 caracteres.")
    private String descricao;

    @Positive(message = "O preço deve ser um valor positivo.")
    private Double preco;

    private int estoque;

    @Size(max = 2000, message = "O campo de URLs de fotos é muito longo.")
    private String urlsFotos;

    @Size(max = 255, message = "O campo de cores disponíveis é muito longo.")
    private String opcoesCores;

    @Size(max = 255, message = "O campo de materiais disponíveis é muito longo.")
    private String opcoesMateriais;

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNomeProduto() { return nomeProduto; }
    public void setNomeProduto(String nomeProduto) { this.nomeProduto = nomeProduto; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public Double getPreco() { return preco; }
    public void setPreco(Double preco) { this.preco = preco; }
    public int getEstoque() { return estoque; }
    public void setEstoque(int estoque) { this.estoque = estoque; }
    public String getUrlsFotos() { return urlsFotos; }
    public void setUrlsFotos(String urlsFotos) { this.urlsFotos = urlsFotos; }
    public String getOpcoesCores() { return opcoesCores; }
    public void setOpcoesCores(String opcoesCores) { this.opcoesCores = opcoesCores; }
    public String getOpcoesMateriais() { return opcoesMateriais; }
    public void setOpcoesMateriais(String opcoesMateriais) { this.opcoesMateriais = opcoesMateriais; }
}