package br.com.pferreira.dao;

import br.com.pferreira.domain.Marca;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

/**
 * @author Pedro Ferreira
 */

public class MarcaDAO implements IMarca{

  @Override
  public Marca cadastrar(Marca marca) {
    EntityManagerFactory entityManagerFactory =
            Persistence.createEntityManagerFactory("excJPAAvancado");
    EntityManager entityManager = entityManagerFactory.createEntityManager();

    entityManager.getTransaction().begin();
    entityManager.persist(marca);
    entityManager.getTransaction().commit();

    entityManager.close();
    entityManagerFactory.close();

    return marca;
  }
}
