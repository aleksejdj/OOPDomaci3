package doctor;

public class Nefrolog extends Doktor{
	private int godinaIskustva;
	
	public Nefrolog() {
		
	}

	public Nefrolog(String ime) {
        super(ime);
	}
	
	public Nefrolog(String ime, String prezime) {
        super(ime, prezime);
	}
	
	public Nefrolog(String ime, String prezime, String ustanova) {
        super(ime, prezime, ustanova);
	}
	
	public Nefrolog(String ime, String prezime, String ustanova, String datumZaposlenja) {
        super(ime, prezime, ustanova, datumZaposlenja);
	}
	
	public Nefrolog(String ime, String prezime, String ustanova, String datumZaposlenja, int godinaIskustva) {
	        super(ime, prezime, ustanova, datumZaposlenja);
	        this.godinaIskustva = godinaIskustva;
    }
	
	public int getGodinaIskustva() {
		return godinaIskustva;
	}
	
	public void setGodinaIskustva(int godinaIskustva) {
		this.godinaIskustva = godinaIskustva;
	}
}
