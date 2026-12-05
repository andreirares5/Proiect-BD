package ro.agentie.turism.model;

/** Clasa pentru reprezentarea unei localitati (entitatea Localitati).
 * @author Șolcă Andrei-Rareș
 * @version 04 Decembrie 2026
 */

public class Localitate
{
    private int localitateID;
    private String denumire;
    private String judet;
    private String regiune;

    public Localitate(int localitateID, String denumire, String judet, String regiune)
    {
        this.localitateID = localitateID;
        this.denumire = denumire;
        this.judet = judet;
        this.regiune = regiune;
    }

    public int getLocalitateID() { return localitateID; }

    public String getDenumire() {return denumire;}

    public String getJudet() {return judet;}

    public String getRegiune() {return regiune;}

    public void setDenumire(String denumire) {this.denumire = denumire;}

    public void setJudet(String judet) {this.judet = judet;}

    public void setRegiune(String regiune) {this.regiune = regiune;}
}

