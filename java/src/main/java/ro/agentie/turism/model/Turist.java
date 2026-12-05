package ro.agentie.turism.model;

import java.time.LocalDate;

/** Clasa pentru reprezentarea unui turist (entitatea Turisti).
 * @author Șolcă Andrei-Rareș
 * @version 26 Noiembrie 2026
 */

public class Turist
{
    private int turistID;
    private String nume;
    private String prenume;
    private String email;
    private String numarDeTelefon;
    private LocalDate dataNasterii;
    private String tara;

    public Turist(int turistID, String nume, String prenume, String email, String numarDeTelefon, LocalDate dataNasterii, String tara)
    {
        this.turistID = turistID;
        this.nume = nume;
        this.prenume = prenume;
        this.email = email;
        this.numarDeTelefon = numarDeTelefon;
        this.dataNasterii = dataNasterii;
        this.tara = tara;
    }

    public int getTuristID() {return turistID;}

    public String getNume()
    {
        return nume;
    }

    public String getPrenume()
    {
        return prenume;
    }

    public String getEmail() { return email; }

    public String getNumarDeTelefon()
    {
        return numarDeTelefon;
    }

    public LocalDate getDataNasterii()
    {
        return dataNasterii;
    }

    public String  getTara()
    {
        return tara;
    }

    public void setNume(String nume)
    {
        this.nume = nume;
    }

    public void setPrenume(String prenume)
    {
        this.prenume = prenume;
    }

    public void setEmail(String email)
    {
        this.email = email;
    }

    public void setNumarDeTelefon(String numarDeTelefon)
    {
        this.numarDeTelefon = numarDeTelefon;
    }

    public void setDataNasterii(LocalDate dataNasterii)
    {
        this.dataNasterii = dataNasterii;
    }

    public void setTara(String tara)
    {
        this.tara = tara;
    }
}
