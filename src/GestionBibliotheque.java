public class GestionBibliotheque { 
    public static void main(String[] args) { 
        Livre l = new Livre("1984", "George Orwell"); 
        DVD d = new DVD("Inception", "Nolan"); 
 
        Utilisateur u = new Utilisateur("Karim"); 
 
        u.emprunterObjet(l); 
        u.emprunterObjet(d); 
 
        l.retourner(); 
    } 
}