package models;
public abstract class Compte {
    protected String numero;
    protected String nomClient;
    protected double solde;
    public Compte(String numero, String nomClient, double solde) {
        this.numero = numero; this.nomClient = nomClient; this.solde = solde;
    }
    public String getNumero(){return numero;}
    public String getNomClient(){return nomClient;}
    public double getSolde(){return solde;}
    public void setNomClient(String nomClient){this.nomClient = nomClient;}
    public void deposer(double montant){solde += montant;}
    public void retirer(double montant){ if(montant<=solde) solde-=montant; }
    public abstract void afficherInfos();
}