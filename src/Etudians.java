import java.util.ArrayList;

public class Etudians {

    private String nom;
    private int age;
    private ArrayList<Float>  notes;


    public Etudians(String nom, int age) {
        this.nom = nom;
        this.notes = new ArrayList<>();
        this.age = age;
    }


    public String getNom() {return nom;}
    public void setNom(String nom) { this.nom = nom; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }



    public void addNote(float note){
        notes.add(note);

    }

    public void lireNotes() {

        for(int i = 0; i < notes.size(); i++){
            System.out.println("Note " + i + " : " + notes.get(i));
        }

    }

    public ArrayList<Float> getNotes(){
        return notes;
    }

    public float VoirNote(int n){
        return this.notes.get(n);

    }

    public void Modify(int i , float n){
        this.notes.set(i , n);
    }

    public float moyenne() {

        float somme = 0;

        for(int i = 0; i < notes.size(); i++){
            somme = somme + notes.get(i);
        }

        return somme / notes.size();
    }





}
