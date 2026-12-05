package ro.agentie.turism.model;

import java.math.BigDecimal;

/** Clasa pentru reprezentarea unui obiectiv(entitatea Obiective).
 * @author Șolcă Andrei-Rareș
 * @version 04 Decembrie 2026
 */

public class Obiectiv
{
    private int obiectivID;
    private String denumire;
    private String tip;
    private BigDecimal pretIntrare;
    private int localitateID;

    public Obiectiv(int obiectivID, String denumire, String tip, BigDecimal pretIntrare, int localitateID)
    {
        this.obiectivID = obiectivID;
        this.denumire = denumire;
        this.tip = tip;
        this.pretIntrare = pretIntrare;
        this.localitateID = localitateID;
    }

    public int getObiectivID() { return obiectivID; }

    public String getDenumire() { return denumire; }

    public String getTip() { return tip; }

    public BigDecimal getPretIntrare() { return pretIntrare; }

    public int getLocalitateID() { return localitateID; }

    public void setDenumire(String denumire) { this.denumire = denumire; }

    public void setTip(String tip) { this.tip = tip; }

    public void setPretIntrare(BigDecimal pretIntrare) { this.pretIntrare = pretIntrare; }

    public void setLocalitateID(int localitateID) { this.localitateID = localitateID; }
}
