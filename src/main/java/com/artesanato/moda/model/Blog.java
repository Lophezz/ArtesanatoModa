package com.artesanato.moda.model;

import java.time.LocalDateTime;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.hibernate.annotations.UpdateTimestamp;

@Entity
@Table(name = "tb_blog")
public class Blog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O título é obrigatório.")
    @Size(min = 5, max = 150, message = "O título deve ter entre 5 e 150 caracteres.")
    private String titulo;

    @NotBlank(message = "O conteúdo é obrigatório.")
    @Size(min = 10, max = 5000, message = "O conteúdo deve ter entre 10 e 5000 caracteres.")
    private String conteudo;

    @Size(max = 1000, message = "A URL da foto é muito longa.")
    private String urlFotoPost;

    @UpdateTimestamp
    private LocalDateTime dataPublicacao;

    @Size(max = 100)
    private String autor;

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getConteudo() { return conteudo; }
    public void setConteudo(String conteudo) { this.conteudo = conteudo; }
    public String getUrlFotoPost() { return urlFotoPost; }
    public void setUrlFotoPost(String urlFotoPost) { this.urlFotoPost = urlFotoPost; }
    public LocalDateTime getDataPublicacao() { return dataPublicacao; }
    public void setDataPublicacao(LocalDateTime dataPublicacao) { this.dataPublicacao = dataPublicacao; }
    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }
}