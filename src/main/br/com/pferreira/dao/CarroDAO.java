package br.com.pferreira.dao;

import br.com.pferreira.domain.Carro;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

/**
 * @author Pedro Ferreira
 */

public class CarroDAO implements ICarroDAO{


  @Override
  public Carro cadastrar(Carro carro) {
    EntityManagerFactory entityManagerFactory =
            Persistence.createEntityManagerFactory("excJPAAvancado");
    EntityManager entityManager = entityManagerFactory.createEntityManager();

    entityManager.getTransaction().begin();
    entityManager.persist(carro);
    entityManager.getTransaction().commit();

    entityManager.close();
    entityManagerFactory.close();

    return carro;
  }
}
