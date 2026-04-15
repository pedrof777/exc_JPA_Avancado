package br.com.pferreira;

import br.com.pferreira.dao.AcessorioDAO;
import br.com.pferreira.dao.IAcessorio;
import br.com.pferreira.domain.Acessorio;
import br.com.pferreira.domain.Carro;
import org.junit.Test;

import static org.junit.Assert.assertNotNull;

/**
 * @author Pedro Ferreira
 */

public class AcessorioDAOTest {

  IAcessorio acessorioDAO;

  public AcessorioDAOTest(){
    acessorioDAO = new AcessorioDAO();
  }

  @Test
  public void cadastrar(){
    Acessorio acessorio = new Acessorio();
    acessorio.setNome("Parachoque esportivo");
    acessorio.setCodigo("A5");

    acessorio = acessorioDAO.cadastrar(acessorio);
    assertNotNull(acessorio);
    assertNotNull(acessorio.getId());

  }

}
