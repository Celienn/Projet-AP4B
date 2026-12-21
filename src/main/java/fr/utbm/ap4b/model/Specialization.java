package fr.utbm.ap4b.model;


// Version public 

public final class Specialization {
    public  final String NAME;
    public final int ID;
    private static int count = 1;

    public Specialization(String name) {
        this.NAME = name;
        this.ID = count++;
    }
 
}


// Version private avec getter 

// public final class Specialization {
//     private final String NAME;
//     private final int ID;
//     private static int count = 1;

//     public Specialization(String name) {

//         this.NAME = name;
//         this.ID = count++;
//     }

//     public String getName() {
//         return this.NAME;
//     }
    
//     public int getId() {
//         return this.ID;
//     }
 
// }

// public record Specialization (String name, int id) {}