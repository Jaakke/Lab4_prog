package environment;

import characters.Character;
import items.Item;

import java.util.ArrayList;
import java.util.List;

public class Environment {
    private final Location location;
    private final List<Character> characters = new ArrayList<>();
    private final List<Item> items = new ArrayList<>();

    public Environment(Location location) {
        this.location = location;
    }

    public void addCharacter(Character c) {
        characters.add(c);
    }

    public void addItem(Item i) {
        items.add(i);
    }

    public List<Character> getCharacters() {
        return characters;
    }

    public List<Item> getItems() {
        return items;
    }
}