package br.com.pferreira.dao;

import br.com.pferreira.domain.Acessorio;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

/**
 * @author Pedro Ferreira
 */

public class AcessorioDAO implements IAcessorio{

  @Override
  public Acessorio cadastrar(Acessorio acessorio) {
    EntityManagerFactory entityManagerFactory =
            Persistence.createEntityManagerFactory("excJPAAvancado");
    EntityManager entityManager = entityManagerFactory.createEntityManager();

    entityManager.getTransaction().begin();
    entityManager.persist(acessorio);
    entityManager.getTransaction().commit();

    entityManager.close();
    entityManagerFactory.close();

    return acessorio;
  }
}
