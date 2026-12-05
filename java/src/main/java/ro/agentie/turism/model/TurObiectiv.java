package ro.agentie.turism.model;

/** Clasa pentru reprezentarea legaturii tur-obiectiv(entitatea Tururi_Obiective).
 * @author Șolcă Andrei-Rareș
 * @version 04 Decembrie 2026
 */
public class TurObiectiv
{
    private int turID;
    private int obiectivID;
    private int ziua;

    public TurObiectiv(int turID, int obiectivID, int ziua)
    {
        this.turID = turID;
        this.obiectivID = obiectivID;
        this.ziua = ziua;
    }

    public int getTurID() {return turID;}

    public int getObiectivID() {return obiectivID;}

    public int getZiua() {return ziua;}

    public void setTurID(int turID) {this.turID = turID;}

    public void setObiectivID(int obiectivID) {this.obiectivID = obiectivID;}

    public void setZiua(int ziua) {this.ziua = ziua;}
}
