package doctor;

public abstract class Doktor {
	private String ime;
	private String prezime;
	private String ustanova;
	private String datumZaposlenja;
	
	public Doktor() {
		
	}
	
	public Doktor(String ime) {
        this.ime = ime;
	}
	
	public Doktor(String ime, String prezime) {
        this.ime = ime;
        this.prezime = prezime;
	}
	
	public Doktor(String ime, String prezime, String ustanova) {
        this.ime = ime;
        this.prezime = prezime;
        this.ustanova = ustanova;
	}
	
	public Doktor(String ime, String prezime, String ustanova, String datumZaposlenja) {
        this.ime = ime;
        this.prezime = prezime;
        this.ustanova = ustanova;
        this.datumZaposlenja = datumZaposlenja;
	}
	
    public String getIme() {
        return ime;
    }

    public void setIme(String ime) {
        this.ime = ime;
    }

    public String getPrezime() {
        return prezime;
    }

    public void setPrezime(String prezime) {
        this.prezime = prezime;
    }

    public String getUstanova() {
        return ustanova;
    }

    public void setUstanova(String ustanova) {
        this.ustanova = ustanova;
    }

    public String getDatumZaposlenja() {
        return datumZaposlenja;
    }

    public void setDatumZaposlenja(String datumZaposlenja) {
        this.datumZaposlenja = datumZaposlenja;
    }

}
