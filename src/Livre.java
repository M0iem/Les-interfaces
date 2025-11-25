public class Livre implements Empruntable { 
    private String titre; 
    private String auteur; 
    private boolean estEmprunte = false; 
 
    public Livre(String titre, String auteur) { 
        this.titre = titre; 
        this.auteur = auteur; 
    } 
 
    public void emprunter() { 
        estEmprunte = true; 
        System.out.println("Livre emprunté : " + titre); 
    } 
 
    public void retourner() { 
        estEmprunte = false; 
        System.out.println("Livre retourné : " + titre); 
    } 
} 
 