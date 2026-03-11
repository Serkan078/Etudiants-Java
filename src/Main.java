public class Main {
    public static void main(String[] args) {

        Etudians etudians1 = new Etudians("Serkan",  18 );

        System.out.println("Nom : "+ etudians1.getNom());
        System.out.println("Age : "+ etudians1.getAge());
        System.out.println(" ");

        etudians1.addNote(18.5f);
        etudians1.addNote(13.0f);
        etudians1.addNote(5.8f);



        System.out.println("notes : "+ etudians1.getNotes());


        System.out.println("votre note est : " + etudians1.VoirNote(2));
        etudians1.Modify(1,20);


        System.out.println("notes : "+ etudians1.getNotes());

        etudians1.lireNotes();

        System.out.println("Moyenne : " + etudians1.moyenne());








    }
}