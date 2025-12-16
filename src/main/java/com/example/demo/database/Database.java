package com.example.demo.database;

import com.example.demo.model.Pokemon;

import java.util.ArrayList;
import java.util.List;

public class Database {

    private static Database instance;

    private List<Pokemon> pokemonList = new ArrayList<>();

    private Database() {}

    public static Database getInstance() { //Singleton mönster
        if(instance == null) {
            instance = new Database();
        }
        return instance;
    }

    public void addPokemon(Pokemon pokemon) {
        pokemonList.add(pokemon);
    }

    public List<Pokemon> getPokemonList() {
        return pokemonList;
    }

}
