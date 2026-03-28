package sn.Fatoumata.l2gl.app.model;

public class Vehicule {
    
    private String immatriculation;
    private int km;
    private int annee;
    private String etat;
    private boolean loue;

    public Vehicule(String i, int km, int a, String e) {
        this.immatriculation = i;
        this.km = km;
        this.annee = a;
        this.etat = e;
        this.loue = false;
    }

    public String getImmatriculation() { return immatriculation; }
    public int getKm() { return km; }
    public int getAnnee() { return annee; }
    public String getEtat() { return etat; }
    public boolean isLoue() { return loue; }

    public void setEtat(String e) { this.etat = e; }
    public void setKm(int km) { this.km = km; }
}
