package br.com.pferreira.domain;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

/**
 * @author Pedro Ferreira
 */

@Entity
@Table(name = "TB_MARCA")
public class Marca {

  @Id
  @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "marca_sq")
  @SequenceGenerator(name = "marca_sq", sequenceName = "sq_marca", initialValue = 1, allocationSize = 1)
  private Long id;

  @Column(name = "CODIGO")
  private String codigo;

  @Column(name = "MARCA")
  private String marca;

  @Column(name = "MODELO")
  private String modelo;

  @OneToMany(mappedBy = "marca")
  private List<Carro> carros;

  public Marca(){this.carros = new ArrayList<>();}

  public String getCodigo() {
    return codigo;
  }

  public void setCodigo(String codigo) {
    this.codigo = codigo;
  }

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public String getMarca() {
    return marca;
  }

  public void setMarca(String marca) {
    this.marca = marca;
  }

  public String getModelo() {
    return modelo;
  }

  public void setModelo(String modelo) {
    this.modelo = modelo;
  }

  public List<Carro> getCarros() {
    return carros;
  }

  public void setCarros(List<Carro> carros) {
    this.carros = carros;
  }

  public void addCarro(Carro carro){
    this.carros.add(carro);
  }
}
