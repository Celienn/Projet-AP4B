package fr.utbm.ap4b.model;

import java.util.ArrayList; // Import the ArrayList class
import java.util.List;
import java.util.function.Supplier;


// public abstract class Deck {
public class Deck <T extends Card> {

    private List<T> cards;

    public Deck(Supplier<List<T>> generator) {
        this.cards = generator.get(); // Exécute la fonction pour récupérer la liste
    }

    public Deck() {
        this.cards = new ArrayList<>(); // Initialise un paquet vide par défaut
    }





}



//    abstract Deck<T extends Card> {

//         + draw() : T
//         + pick(index : int) : T
//         + getCards() : List<T>
//         + isEmpty() : boolean
//         + size() : int
//         + reset() : boolean
//         + shuffle() : boolean
//         + sort() : boolean