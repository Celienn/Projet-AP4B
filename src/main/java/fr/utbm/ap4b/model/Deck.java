package fr.utbm.ap4b.model;

import java.util.ArrayList; // Import the ArrayList class
import java.util.function.Supplier;


// public abstract class Deck {
public class Deck <T extends Card> {

    ArrayList<T> arrayOfCards;


    // Exemple d'utilisation pour Supplier
    // Deck<Card> standardDeck = new Deck<>(() -> createStandardCards());
    // Deck<Card> shuffledDeck = new Deck<>(this::createShuffledCards);


    public Deck(Supplier<ArrayList<T>> generator) {
        this.arrayOfCards = generator.get();
    }
    



    // void set(T value) {
    //     this.value = value;
    // }

    // public T get() {
    //     return value;
    // }

}



//    abstract Deck<T extends Card> {
//         - cards : List<T>

//         + Deck(generator : Supplier<List<T>>)
//         + Deck()
//         + draw() : T
//         + pick(index : int) : T
//         + getCards() : List<T>
//         + isEmpty() : boolean
//         + size() : int
//         + reset() : boolean
//         + shuffle() : boolean
//         + sort() : boolean