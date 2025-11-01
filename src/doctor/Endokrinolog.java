package doctor;

public class Endokrinolog extends Doktor{
    private int prosecnoVremePregleda;
    
    public Endokrinolog() {
    	
    }
    
    public Endokrinolog(String ime) {
        super(ime);
    }
    
    public Endokrinolog(String ime, String prezime) {
        super(ime, prezime);
    }
    
    public Endokrinolog(String ime, String prezime, String ustanova) {
        super(ime, prezime, ustanova);
    }
    
    public Endokrinolog(String ime, String prezime, String ustanova, String datumZaposlenja) {
        super(ime, prezime, ustanova, datumZaposlenja);
    }
    
    public Endokrinolog(String ime, String prezime, String ustanova, String datumZaposlenja, int prosecnoVremePregleda) {
        super(ime, prezime, ustanova, datumZaposlenja);
        this.prosecnoVremePregleda = prosecnoVremePregleda;
    }
    
    public int getProsecnoVremePregleda() {
        return prosecnoVremePregleda;
    }

    public void setProsecnoVremePregleda(int prosecnoVremePregleda) {
        this.prosecnoVremePregleda = prosecnoVremePregleda;
    }
}
