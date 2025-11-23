package ui;
import java.util.*; import models.*; import services.MobileMoneyService;
public class MainApp {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        MobileMoneyService service = new MobileMoneyService();
        while(true){
            System.out.println("\n===== M-PESA =====");
            System.out.println("1. Créer un compte");
            System.out.println("2. Dépôt");
            System.out.println("3. Transfert");
            System.out.println("4. Modifier nom client");
            System.out.println("5. Supprimer un compte");
            System.out.println("6. Lister comptes");
            System.out.println("7. Quitter");
            int choix = sc.nextInt();
            switch(choix){
                case 1:
                    System.out.print("Numéro : "); String num = sc.next();
                    System.out.print("Nom client : "); String nom = sc.next();
                    System.out.print("Solde initial : "); double solde = sc.nextDouble();
                    System.out.print("Type (1=Standard,2=Premium): "); int type = sc.nextInt();
                    if(type==1) service.creerCompte(new CompteStandard(num,nom,solde));
                    else service.creerCompte(new ComptePremium(num,nom,solde));
                    break;
                case 2:
                    System.out.print("Numéro compte : "); num=sc.next();
                    System.out.print("Montant : "); double m=sc.nextDouble();
                    Compte c = service.rechercher(num); if(c!=null) c.deposer(m);
                    break;
                case 3:
                    System.out.print("Source : "); String src=sc.next();
                    System.out.print("Destination : "); String dst=sc.next();
                    System.out.print("Montant : "); double mt=sc.nextDouble();
                    service.transferer(src,dst,mt); break;
                case 4:
                    System.out.print("Numéro : "); num=sc.next();
                    c = service.rechercher(num);
                    if(c!=null){ System.out.print("Nouveau nom : "); c.setNomClient(sc.next()); }
                    break;
                case 5:
                    System.out.print("Numéro : "); num=sc.next();
                    service.supprimerCompte(num); break;
                case 6:
                    service.listerComptes(); break;
                case 7: return;
            }
        }
    }
}