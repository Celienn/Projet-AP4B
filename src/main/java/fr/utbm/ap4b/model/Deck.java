package fr.utbm.ap4b.model;

import java.util.ArrayList;
import java.util.Collections;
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

    public T draw() {
        return this.cards.get(0);
    }

    public T pick(int index) {
        return this.cards.get(index);
    }

    public List<T> getCards() {
        return this.cards;
    }

    public boolean isEmpty() {
        return this.cards.isEmpty();
    }

    public int size() {
        return this.cards.size();
    }

    public boolean reset() {

        this.cards.clear();

        if (this.cards.isEmpty()) {return true;}

        return false;

    }



    public boolean shuffle() {

        List<T> copy = new ArrayList<>(this.cards);
        System.out.println(this.cards);

        System.out.println(this.cards == copy);


        Collections.shuffle(this.cards);

        System.out.println(this.cards);
        System.out.println(copy);

        if (this.cards != copy) {return true;}

        return false;

    }

 

}



//    abstract Deck<T extends Card> {
//         + shuffle() : boolean
//         + sort() : boolean