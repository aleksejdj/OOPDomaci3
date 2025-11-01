package doctor;

public class Kardiolog extends Doktor{
    private int brojOperacija;
    
    public Kardiolog() {
    	
    }
    
    public Kardiolog(String ime) {
        super(ime);
    }
    
    public Kardiolog(String ime, String prezime) {
        super(ime, prezime);
    }
    
    public Kardiolog(String ime, String prezime, String ustanova) {
        super(ime, prezime, ustanova);
    }
    
    public Kardiolog(String ime, String prezime, String ustanova, String datumZaposlenja) {
        super(ime, prezime, ustanova, datumZaposlenja);
    }
    
    public Kardiolog(String ime, String prezime, String ustanova, String datumZaposlenja, int brojOperacija) {
        super(ime, prezime, ustanova, datumZaposlenja);
        this.brojOperacija = brojOperacija;
    }

    public int getBrojOperacija() {
        return brojOperacija;
    }

    public void setBrojOperacija(int brojOperacija) {
        this.brojOperacija = brojOperacija;
    }
}
