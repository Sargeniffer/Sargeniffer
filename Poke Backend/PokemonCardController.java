package com.pokemon.catalog.productcatalogservice.pokemon.catalog.Controller;

import com.pokemon.catalog.productcatalogservice.pokemon.catalog.entity.PokemonCard;
import com.pokemon.catalog.productcatalogservice.pokemon.catalog.entity.PokemonCardDao;
import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Get;
import io.micronaut.http.annotation.QueryValue;
import jakarta.inject.Inject;

import java.util.List;

@Controller("/cards")
public class PokemonCardController {
    @Inject
    private PokemonCardDao pokemonCardDao;

    //return all cards
    @Get
    public List<PokemonCard> getAllCards() {
        return pokemonCardDao.findAll();
    }

    //search by name
    @Get("/search")
    public List<PokemonCard> searchByName(@QueryValue String name) {
        return pokemonCardDao.findByName(name);
    }

}
