package ro.agentie.turism.model;

import java.time.LocalDate;
import java.math.BigDecimal;

/** Clasa pentru reprezentarea unui tur(entitatea Tururi).
 * @author Șolcă Andrei-Rareș
 * @version 04 Decembrie 2026
 */

public class Tur
{
    private int turID;
    private String denumire;
    private LocalDate dataPlecare;
    private LocalDate dataIntoarcere;
    private BigDecimal pret;
    private int nrLocuri;
    private int ghidID;
    private int transportID;
    private int localitatePlecareID;

    public Tur(int turID, String denumire, LocalDate dataPlecare, LocalDate dataIntoarcere, BigDecimal pret, int nrLocuri, int ghidID, int transportID, int localitatePlecareID)
    {
        this.turID = turID;
        this.denumire = denumire;
        this.dataPlecare = dataPlecare;
        this.dataIntoarcere = dataIntoarcere;
        this.pret = pret;
        this.nrLocuri = nrLocuri;
        this.ghidID = ghidID;
        this.transportID = transportID;
        this.localitatePlecareID = localitatePlecareID;
    }

    public int getTurID() { return turID; }

    public String getDenumire() { return denumire; }

    public LocalDate getDataPlecare() { return dataPlecare; }

    public LocalDate getDataIntoarcere() { return dataIntoarcere; }

    public BigDecimal getPret() { return pret; }

    public int getNrLocuri() { return nrLocuri; }

    public int getGhidID() { return ghidID; }

    public int getTransportID() { return transportID; }

    public int getLocalitatePlecareID() { return localitatePlecareID; }

    public void setDenumire(String denumire) { this.denumire = denumire; }

    public void setDataPlecare(LocalDate dataPlecare) { this.dataPlecare = dataPlecare; }

    public void setDataIntoarcere(LocalDate dataIntoarcere) { this.dataIntoarcere = dataIntoarcere; }

    public void setPret(BigDecimal pret) { this.pret = pret; }

    public void setNrLocuri(int nrLocuri) { this.nrLocuri = nrLocuri; }

    public void setGhidID(int ghidID) { this.ghidID = ghidID; }

    public void setTransportID(int transportID) { this.transportID = transportID; }

    public void setLocalitatePlecareID(int localitatePlecareID) { this.localitatePlecareID = localitatePlecareID; }
}
