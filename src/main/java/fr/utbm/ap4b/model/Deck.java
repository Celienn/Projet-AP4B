package fr.utbm.ap4b.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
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

        if (this.cards.isEmpty()) {
            throw new IllegalArgumentException(
                "The deck is empty"
            );        
        }

        T cardReturn = this.cards.get(0);
        this.cards.remove(0);

        return cardReturn;
    }

    public T pick(int index) {

        if (!(index >=0 && index <= this.cards.size())) {
            throw new IllegalArgumentException(
                "Index not valid"
            );        
        }

        if (this.cards.isEmpty()) {
            throw new IllegalArgumentException(
                "The deck is empty"
            );        
        }

        T cardReturn = this.cards.get(index);
        this.cards.remove(index);

        return cardReturn;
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

        Collections.shuffle(this.cards);

        if (this.cards.equals(copy)) {return false;}

        return true;
    }


    public boolean sort() {

        if (this.cards.isEmpty()) {
            return true;
        }

        if(this.cards.get(0) instanceof CourseCard) {

            Collections.sort(this.cards, (a, b) -> ((CourseCard) a).getColor().compareTo(((CourseCard) b).getColor()));

            return true;

        } else if(this.cards.get(0) instanceof CurriculumCard) {

            // Comparer par point ?
            // Collections.sort(this.cards, (a, b) -> ((CurriculumCard) a).getPoints().compareTo(((CurriculumCard) b).getPoints()));

            return true;

        }
        
        return false;
    }
        


}

