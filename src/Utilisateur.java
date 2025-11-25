public class Utilisateur { 
    private String nom; 
 
    public Utilisateur(String nom) { 
        this.nom = nom; 
    } 
 
    public void emprunterObjet(Empruntable obj) { 
        System.out.println(nom + " emprunte un objet..."); 
        obj.emprunter(); 
    } 
} 