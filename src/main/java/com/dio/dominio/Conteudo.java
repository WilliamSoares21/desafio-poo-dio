package com.dio.dominio;

public abstract class Conteudo {

  protected static final Double XP_PADRAO = 10.0;

  private String titulo;
  private String descricao;

  public abstract double calcularXp();

  public static Double getXpPadrao() {
    return XP_PADRAO;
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

}
