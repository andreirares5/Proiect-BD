package ro.agentie.turism.model;

/** Clasa pentru reprezentarea unui Ghid(entitatea Ghizi)
 * @author Șolcă Andrei-Rareș
 * @version 04 Decembrie 2026
 */

public class Ghid
{
    private int ghidID;
    private String nume;
    private String prenume;
    private String numarDeTelefon;
    private String limbiVorbite;
    private int vechime;

    public Ghid(int ghidID, String nume, String prenume, String numarDeTelefon, String limbiVorbite, int vechime)
    {
        this.ghidID = ghidID;
        this.nume = nume;
        this.prenume = prenume;
        this.numarDeTelefon = numarDeTelefon;
        this.limbiVorbite = limbiVorbite;
        this.vechime = vechime;
    }

    public int getGhidID()
    {
        return ghidID;
    }

    public String getNume()
    {
        return nume;
    }

    public String getPrenume()
    {
        return prenume;
    }

    public String getNumarDeTelefon()
    {
        return numarDeTelefon;
    }

    public String getLimbiVorbite()
    {
        return limbiVorbite;
    }

    public int getVechime()
    {
        return vechime;
    }

    public void setNume(String nume)
    {
        this.nume = nume;
    }

    public void setPrenume(String prenume)
    {
        this.prenume = prenume;
    }

    public void setNumarDeTelefon(String numarDeTelefon)
    {
        this.numarDeTelefon = numarDeTelefon;
    }

    public void setLimbiVorbite(String limbiVorbite) { this.limbiVorbite = limbiVorbite; }

    public void setVechime(int vechime) { this.vechime = vechime; }
}
