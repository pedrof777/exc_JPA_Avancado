package br.com.pferreira.domain;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;


/**
 * @author Pedro Ferreira
 */

@Entity
@Table(name = "TB_CARRO")
public class Carro {

  @Id
  @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "carro_sq")
  @SequenceGenerator(name = "carro_sq", sequenceName = "sq_carro", initialValue = 1, allocationSize = 1)
  private Long id;

  @Column(name = "CODIGO")
  private String codigo;

  @Column(name = "ANO")
  private Long ano;

  @Column(name = "COR")
  private String cor;

  @ManyToOne
  @JoinColumn(name = "id_marca_fk",
          foreignKey = @ForeignKey(name = ""),
          referencedColumnName = "id", nullable = false)
  private Marca marca;

  @ManyToMany(cascade = {CascadeType.ALL})
  @JoinTable(name = "TB_CARRO_ACESSORIO",
  joinColumns = {@JoinColumn(name = "id_carro_fk")},
  inverseJoinColumns = {@JoinColumn(name = "id_acessorio_fk")})
  private List<Acessorio> acessorios;

  @OneToOne
  @JoinColumn(name = "id_placa_fk",
          foreignKey = @ForeignKey(name = "fk_placa_carro"),
          referencedColumnName = "id", nullable = false)
  private Placa placa;

  public Carro(){
    this.acessorios = new ArrayList<>();
  }

  public List<Acessorio> getAcessorios() {
    return acessorios;
  }

  public void setAcessorios(List<Acessorio> acessorios) {
    this.acessorios = acessorios;
  }

  public Placa getPlaca() {
    return placa;
  }

  public void setPlaca(Placa placa) {
    this.placa = placa;
  }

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

  public Long getAno() {
    return ano;
  }

  public void setAno(Long ano) {
    this.ano = ano;
  }

  public String getCor() {
    return cor;
  }

  public void setCor(String cor) {
    this.cor = cor;
  }

  public Marca getMarca() {
    return marca;
  }

  public void setMarca(Marca marca) {
    this.marca = marca;
  }

  public void addAcessorio(Acessorio acessorio){
    this.acessorios.add(acessorio);
  }
}
