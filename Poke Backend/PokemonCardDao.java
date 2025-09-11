package com.pokemon.catalog.productcatalogservice.pokemon.catalog.entity;

import jakarta.inject.Singleton;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

import java.util.Collections;
import java.util.List;

@Singleton
public class PokemonCardDao {
    @PersistenceContext
    private final EntityManager entityManager;

    public PokemonCardDao(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    @Transactional
    public List<PokemonCard> findByName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return Collections.emptyList();
        }
        return entityManager.createQuery(
                "SELECT c FROM PokemonCard c WHERE LOWER(c.name) LIKE LOWER(:name)", PokemonCard.class)
                .setParameter("name", "%" + name + "%")
                .getResultList();
    }

    @Transactional
    public List<PokemonCard> findAll() {
        return entityManager.createQuery(
                "SELECT t FROM PokemonCard t", PokemonCard.class)
                .getResultList();
    }

    @Transactional
    public void insertCard(PokemonCard card) {
        entityManager.persist(card);
    }
}
