package com.example.demo.controller;

import com.example.demo.database.Database;
import com.example.demo.model.Pokemon;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // Rest Controller, DemoApplication tittar igenom alla klasser, och letar efter Controller
@RequestMapping("/api/pokemon/") // skapar "namnet" efteråt så att vi kommer åt den
public class PokemonController {

    @GetMapping // vilken end-point vi vill komma till
    public List<Pokemon> getPokemons() {
        return Database.getInstance().getPokemonList(); // returnerar listan från Database
    }

    @GetMapping("{name}")
    public Pokemon getPokemon(@PathVariable String name) {

        for(Pokemon pokemon : Database.getInstance().getPokemonList()) {
            if(name.equals(pokemon.getName())) {
                return pokemon;
            }
        }
        return null;

//       return Database.getInstance().getPokemonList().stream() // Lambda
//               .filter(pokemon -> name.equals(pokemon.getName()))
//               .findFirst().orElse(null);
    }

    @PostMapping // Skickar data till databasen,
    public void addPokemon(@RequestBody Pokemon pokemon) {
        Database db = Database.getInstance();
        db.addPokemon(pokemon);
    }

    @PutMapping("{name}")
    public void updatePokemon(@RequestBody Pokemon pokemon,@PathVariable String name) {
        Database db = Database.getInstance();
        List<Pokemon> pokemonToUpdate = db.getPokemonList();

        for(int i = 0; i < pokemonToUpdate.size(); i++) {
            Pokemon p = pokemonToUpdate.get(i);
            if(p.getName().equals(name)) {
                pokemonToUpdate.set(i, pokemon);
            }
        }
    }

    @DeleteMapping("{name}")
    public void deletePokemon(@PathVariable String name) {
        List<Pokemon> pokemons = Database.getInstance().getPokemonList();

        for(Pokemon p : pokemons) {
            if(p.getName().equals(name)) {
                pokemons.remove(p);
                return; //Tar BARA bort FÖRSTA elementet som hittas, även om elemenetet finns flera gånger
            }
        }
    }
}
