package ro.agentie.turism.model;

import java.time.LocalDate;

/** Clasa pentru reprezentarea unei rezervari(entitatea Rezervari).
 * @author Șolcă Andrei-Rareș
 * @version 04 Decembrie 2026
 */

public class Rezervare
{
    private int rezervareID;
    private int turistID;
    private int turID;
    private LocalDate dataRezervarii;
    private int nrPersoane;
    private String statusPlata;

    public Rezervare(int rezervareID, int turistID, int turID, LocalDate dataRezervarii, int nrPersoane, String statusPlata)
    {
        this.rezervareID = rezervareID;
        this.turistID = turistID;
        this.turID = turID;
        this.dataRezervarii = dataRezervarii;
        this.nrPersoane = nrPersoane;
        this.statusPlata = statusPlata;
    }

    public int getRezervareID() { return rezervareID; }

    public int getTuristID() { return turistID; }

    public int getTurID() { return turID; }

    public LocalDate getDataRezervarii() { return dataRezervarii; }

    public int getNrPersoane() { return nrPersoane; }

    public String getStatusPlata() { return statusPlata; }

    public void setTuristID(int turistID) { this.turistID = turistID; }

    public void setTurID(int turID) { this.turID = turID; }

    public void setDataRezervarii(LocalDate dataRezervarii) { this.dataRezervarii = dataRezervarii; }

    public void setNrPersoane(int nrPersoane) { this.nrPersoane = nrPersoane; }

    public void setStatusPlata(String statusPlata) { this.statusPlata = statusPlata; }
}
