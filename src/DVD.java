public class DVD implements Empruntable { 
    private String titre; 
    private String realisateur; 
    private boolean estEmprunte = false; 
 
    public DVD(String titre, String realendeur) { 
        this.titre = titre; 
        this.realisateur = realendeur; 
    } 
 
    public void emprunter() { 
        estEmprunte = true; 
        System.out.println("DVD emprunté : " + titre); 
    } 
 
    public void retourner() { 
        estEmprunte = false; 
        System.out.println("DVD retourné : " + titre); 
    } 
} 
