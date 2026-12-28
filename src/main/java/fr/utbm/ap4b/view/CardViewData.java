package fr.utbm.ap4b.view;

abstract class CardViewData {

    private int uid; // -> Qui lui met une valeur ? la classe elle même avec un compteur static interne ? Un constructeur ? 
    // Les enfants (mauvaise idée, car il peut y avoir des duplicatas)

    // protected int uid; -> Si on veut que les enfants puissent accéder à l'uid

}