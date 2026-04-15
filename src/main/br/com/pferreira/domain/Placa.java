package br.com.pferreira.domain;

import javax.persistence.*;

/**
 * @author Pedro Ferreira
 */

@Entity
@Table(name = "TB_PLACA")
public class Placa {

  @Id
  @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "placa_sq")
  @SequenceGenerator(name = "placa_sq", sequenceName = "sq_placa", initialValue = 1, allocationSize = 1)
  private Long id;

  @Column(name = "CODIGO")
  private String codigo;

  @Column(name = "NUMERO")
  private Long numero;

  @OneToOne(mappedBy = "placa")
  private Carro carro;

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

  public Long getNumero() {
    return numero;
  }

  public void setNumero(Long numero) {
    this.numero = numero;
  }

  public Carro getCarro() {
    return carro;
  }

  public void setCarro(Carro carro) {
    this.carro = carro;
  }
}
