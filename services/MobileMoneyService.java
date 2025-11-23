package services;
import java.util.*; import models.*;
public class MobileMoneyService {
    private List<Compte> comptes = new ArrayList<>();
    public void creerCompte(Compte c){ comptes.add(c); }
    public Compte rechercher(String numero){
        for(Compte c: comptes) if(c.getNumero().equals(numero)) return c;
        return null;
    }
    public void supprimerCompte(String numero){
        Compte c = rechercher(numero);
        if(c!=null) comptes.remove(c);
    }
    public void listerComptes(){
        for(Compte c: comptes){ c.afficherInfos(); System.out.println("------------------"); }
    }
    public void transferer(String src, String dest, double montant){
        Compte c1 = rechercher(src); Compte c2 = rechercher(dest);
        if(c1!=null && c2!=null){ c1.retirer(montant); c2.deposer(montant); }
    }
}