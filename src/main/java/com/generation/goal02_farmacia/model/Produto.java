package com.generation.goal02_farmacia.model;

import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

@Entity
@Table(name="tb_produto")
public class Produto {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY) //auto-increment
	private Long id;
	
	@Column(length=50) 
    @NotBlank(message = "O atributo título é obrigatório!")
    @Size(min=5, max=50, message="O atributo título deve conter no mínimo 05 e no máximo 50 caracteres")
	private String titulo;
	
	@Column(length=1000) 
    @NotBlank(message = "O atributo descrição é obrigatório!")
    @Size(min=5, max=1000, message="O atributo descrição deve conter no mínimo 05 e no máximo 1000 caracteres")
	private String descricao;
	
	@NotBlank(message = "O atributo foto é obrigatório!")
	private String foto;
	
	@NotNull(message = "Preço é obrigatório")
    @Positive(message = "Preço deve ser positivo")
	private BigDecimal preco;
	
	
	//Incluir relacionamento tb_categoria:
	@ManyToOne
	@JsonIgnoreProperties("produto") 
	private Categoria categoria;


	public Long getId() {
		return id;
	}


	public void setId(Long id) {
		this.id = id;
	}


	public String getTitulo() {
		return titulo;
	}


	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}


	public String getDescricao() {
		return descricao;
	}


	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}


	public String getFoto() {
		return foto;
	}


	public void setFoto(String foto) {
		this.foto = foto;
	}


	public BigDecimal getPreco() {
		return preco;
	}


	public void setPreco(BigDecimal preco) {
		this.preco = preco;
	}


	public Categoria getCategoria() {
		return categoria;
	}


	public void setCategoria(Categoria categoria) {
		this.categoria = categoria;
	}
	
	
	

}
