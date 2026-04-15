package br.com.pferreira;

import br.com.pferreira.dao.*;
import br.com.pferreira.domain.Acessorio;
import br.com.pferreira.domain.Carro;
import br.com.pferreira.domain.Marca;
import br.com.pferreira.domain.Placa;
import org.junit.Test;

import static org.junit.Assert.assertNotNull;

/**
 * @author Pedro Ferreira
 */

public class CarroDAOTest {

  ICarroDAO carroDAO;

  IAcessorio acessorioDAO;

  IMarca marcaDAO;

  IPlaca placaDAO;

  public CarroDAOTest(){
    carroDAO = new CarroDAO();
    acessorioDAO = new AcessorioDAO();
    marcaDAO = new MarcaDAO();
    placaDAO = new PlacaDAO();
  }


  @Test
  public void cadastrar(){
    Placa placa = criarPlaca("J4");
    Marca marca = criarMarca("J4");
    Acessorio acessorio1 = criarAcessorio("A1");
    Acessorio acessorio2 = criarAcessorio("A2");

    Carro carro = new Carro();
    carro.setMarca(marca);
    carro.setPlaca(placa);
    carro.setAno(2010L);
    carro.setCodigo("J4");
    carro.addAcessorio(acessorio1);
    carro.addAcessorio(acessorio2);
    carro.setCor("vermelho");

    acessorio2.addCarro(carro);
    acessorio1.addCarro(carro);
    carro = carroDAO.cadastrar(carro);

    assertNotNull(carro);
    assertNotNull(carro.getId());

  }


  private Acessorio criarAcessorio(String codigo){
    Acessorio acessorio = new Acessorio();
    acessorio.setCodigo(codigo);
    acessorio.setNome("Aerofolio");
    return acessorio;
  }

  private Marca criarMarca(String codigo){
    Marca marca = new Marca();
    marca.setCodigo(codigo);
    marca.setMarca("Fiat");
    marca.setModelo("Sedan");
    return marcaDAO.cadastrar(marca);
  }

  private Placa criarPlaca(String codigo){
    Placa placa = new Placa();
    placa.setCodigo(codigo);
    placa.setNumero(2304L);
    return placaDAO.cadastrar(placa);
  }

}
