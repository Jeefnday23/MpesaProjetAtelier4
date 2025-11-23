package models;
public class ComptePremium extends Compte {
    private double cashback = 0.02;
    public ComptePremium(String numero, String nomClient, double solde){
        super(numero, nomClient, solde);
    }
    @Override
    public void deposer(double montant){
        super.deposer(montant);
        solde += montant * cashback;
    }
    @Override
    public void afficherInfos(){
        System.out.println("=== COMPTE PREMIUM ===");
        System.out.println("Numéro : "+numero);
        System.out.println("Client : "+nomClient);
        System.out.println("Solde  : "+solde+" FC");
        System.out.println("Cashback : 2%");
    }
}