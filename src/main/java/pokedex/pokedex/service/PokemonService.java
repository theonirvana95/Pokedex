package pokedex.pokedex.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import pokedex.pokedex.model.Pokemon;

import java.util.Map;

@Service
public class PokemonService {

    private final String BASE_URL = "https://pokeapi.co/api/v2/pokemon/";

    public Pokemon getPokemon(String name) {

        RestTemplate restTemplate = new RestTemplate();

        Map<String, Object> response =
                restTemplate.getForObject(BASE_URL + name.toLowerCase(), Map.class);

        String pokemonName = (String) response.get("name");

        int height = (int) response.get("height");
        int weight = (int) response.get("weight");

        Map<String, Object> sprites = (Map<String, Object>) response.get("sprites");
        String image = (String) sprites.get("front_default");

        var typesArray = (java.util.List<Map<String, Object>>) response.get("types");
        Map<String, Object> typeInfo =
                (Map<String, Object>) typesArray.get(0).get("type");

        String type = (String) typeInfo.get("name");

        return new Pokemon(pokemonName, height, weight, type, image);
    }
}