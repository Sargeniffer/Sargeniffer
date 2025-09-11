package com.pokemon.catalog.productcatalogservice.pokemon.catalog.entity;

import io.micronaut.http.server.cors.CrossOrigin;
import io.micronaut.serde.annotation.Serdeable;
import jakarta.persistence.*;

import java.math.BigDecimal;
@Serdeable
@Table(name = "POKEMON_CATALOG")
@Entity
@CrossOrigin(allowedOrigins = "http://localhost:8080/cards/search?name=" )
public class PokemonCard {

    @GeneratedValue(strategy = GenerationType.IDENTITY) // Optional but good to specify
    @Id
    @Column(name = "PKM_ID")
    private Long id;
    @Column(name = "PKM_NAME")
    private String name;
    @Column(name = "PKM_TYPE")
    private String type;
    @Column(name = "PKM_RARITY")
    private String rarity;
    @Column(name = "PKM_HP")
    private short HP;
    @Column(name = "PKM_PRICE")
    private BigDecimal price;
    @Column(name = "PKM_IMAGEURL")
    private String imageURL;

    // Default constructor is required for JPA
    public PokemonCard() {
    }

    public PokemonCard(String name, String type, String rarity, short HP, BigDecimal price, String imageURL, Long id) {
        this.name = name;
        this.type = type;
        this.rarity = rarity;
        this.HP = HP;
        this.price = price;
        this.imageURL = imageURL;
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getRarity() {
        return rarity;
    }

    public void setRarity(String rarity) {
        this.rarity = rarity;
    }

    public double getHP() {
        return HP;
    }

    public void setHP(short HP) {
        this.HP = HP;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public String getImageURL() {
        return imageURL;
    }

    public void setImageURL(String imageURL) {
        this.imageURL = imageURL;
    }
}

