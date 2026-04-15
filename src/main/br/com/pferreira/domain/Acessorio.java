package br.com.pferreira.domain;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

/**
 * @author Pedro Ferreira
 */

@Entity
@Table(name = "TB_ACESSORIO")
public class Acessorio {

  @Id
  @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "acessorio_sq")
  @SequenceGenerator(name = "acessorio_sq", sequenceName = "sq_acessorio", initialValue = 1, allocationSize = 1)
  private Long id;

  @Column(name = "CODIGO")
  private String codigo;

  @Column(name = "NOME")
  private String nome;

  @ManyToMany(mappedBy = "acessorios")
  private List<Carro> carros;

  public  Acessorio(){this.carros = new ArrayList<>();}

  public List<Carro> getCarros() {
    return carros;
  }

  public void setCarros(List<Carro> carros) {
    this.carros = carros;
  }

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public String getCodigo() {
    return codigo;
  }

  public void setCodigo(String codigo) {
    this.codigo = codigo;
  }

  public String getNome() {
    return nome;
  }

  public void setNome(String nome) {
    this.nome = nome;
  }

  public void addCarro(Carro carro){
    this.carros.add(carro);
  }

  public void addCarro() {
  }
}
