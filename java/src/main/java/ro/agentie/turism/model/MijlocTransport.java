package ro.agentie.turism.model;

/** Clasa pentru reprezentarea unui mijloc de transport(entitatea Mijloace_Transport).
 * @author Șolcă Andrei-Rareș
 * @version 04 Decembrie 2026
 */

public class MijlocTransport
{
    private int transportID;
    private String tip;
    private String numarInmatriculare;
    private int capacitate;
    private String firma;

    public MijlocTransport(int transportID, String tip, String numarInmatriculare, int capacitate, String firma)
    {
        this.transportID = transportID;
        this.tip = tip;
        this.numarInmatriculare = numarInmatriculare;
        this.capacitate = capacitate;
        this.firma = firma;
    }

    public int getTransportID() { return transportID;}

    public String getTip() { return tip; }

    public String getNumarInmatriculare() { return numarInmatriculare; }

    public int getCapacitate() { return capacitate; }

    public String getFirma() { return firma; }

    public void setTip(String tip) { this.tip = tip; }

    public void setNumarInmatriculare(String numarInmatriculare){ this.numarInmatriculare = numarInmatriculare; }

    public void setCapacitate(int capacitate) { this.capacitate = capacitate; }

    public void setFirma(String firma) { this.firma = firma; }
}
