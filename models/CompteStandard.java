package models;
public class CompteStandard extends Compte {
    public CompteStandard(String numero, String nomClient, double solde){
        super(numero, nomClient, solde);
    }
    @Override
    public void afficherInfos(){
        System.out.println("=== COMPTE STANDARD ===");
        System.out.println("Numéro : "+numero);
        System.out.println("Client : "+nomClient);
        System.out.println("Solde  : "+solde+" FC");
    }
}