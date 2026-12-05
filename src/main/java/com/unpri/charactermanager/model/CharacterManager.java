package com.unpri.charactermanager.model;

import java.util.ArrayList;
import java.util.List;

public class CharacterManager {

    private final List<Character> characters = new ArrayList<>();

    private static final int MAX_CHARACTERS = 20;

    // Menambahkan karakter
    public boolean addCharacter(Character character) {
        if (character == null) {
            return false;
        }

        if (characters.size() >= MAX_CHARACTERS) {
            return false;
        }

        if (findByName(character.getName()) != null) {
            return false;
        }

        characters.add(character);
        return true;
    }

    // Mencari karakter berdasarkan nama
    public Character findByName(String name) {
        if (name == null) {
            return null;
        }

        for (Character character : characters) {
            if (character.getName().equalsIgnoreCase(name)) {
                return character;
            }
        }

        return null;
    }

   // Mencari karakter berdasarkan role
public List<Character> findByType(CharacterType type) {

    List<Character> result = new ArrayList<>();

    for (Character character : characters) {

        if (type == null || character.getType() == type) {
            result.add(character);
        }
    }

    return result;
}

    // Menghapus karakter berdasarkan nama
    public boolean removeCharacter(String name) {
        Character character = findByName(name);

        if (character == null) {
            return false;
        }

        characters.remove(character);
        return true;
    }

    // Mengambil seluruh karakter
    public List<Character> getAllCharacters() {
        return new ArrayList<>(characters);
    }

    public int getTotalCharacters() {
        return characters.size();
    }
}