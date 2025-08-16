package com.alura.forum.domain;


import jakarta.persistence.*;
import java.time.Instant;

@Entity @Table(name="topicos")
public class Topico {

  @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
  private Long id;

  @Column(nullable=false, length=140)
  private String titulo;

  @Column(nullable=false, columnDefinition="TEXT")
  private String mensagem;

  @Column(nullable=false, length=80)
  private String curso;

  @Column(nullable=false, updatable=false)
  private Instant dataCriacao = Instant.now();

  @ManyToOne(optional=false, fetch=FetchType.LAZY)
  private Usuario autor;

  public Topico() {}

  public Topico(String titulo, String mensagem, String curso, Usuario autor) {
      this.titulo=titulo; this.mensagem=mensagem; this.curso=curso; this.autor=autor;
  }

  public Long getId() {
      return id;
  }

  public String getTitulo() {
      return titulo;
  }

  public String getMensagem() {
      return mensagem;
  }

  public String getCurso() {
      return curso;
  }

  public Instant getDataCriacao() {
      return dataCriacao;
  }

  public Usuario getAutor() {
      return autor;
  }

  public void setTitulo(String v) {
      this.titulo=v;
  }

  public void setMensagem(String v) {
      this.mensagem=v;
  }

  public void setCurso(String v) {
      this.curso=v;
  }

  public void setAutor(Usuario a) {
      this.autor=a;
  }

}
