package doctor;

public class TestDoktor {
	public static void main(String[] args) {
        Nefrolog n = new Nefrolog("Pera", "Perović", "VMA", "01.01.2005.", 20);
        Kardiolog k = new Kardiolog("Jovan", "Jovanović", "Klinički centar", "01.01.2002.", 2000);
        Endokrinolog e= new Endokrinolog("Nikola", "Nikolić", "Dom zdravlja", "01.01.2011.", 30);

        System.out.println("NEFROLOG");
        System.out.println(n.getIme() + " " + n.getPrezime());
        System.out.println("Ustanova: " + n.getUstanova());
        System.out.println("Datum zaposlenja: " + n.getDatumZaposlenja());
        System.out.println("Godina iskustva: " + n.getGodinaIskustva());
        
        System.out.println("KARDIOLOG");
        System.out.println(k.getIme() + " " + k.getPrezime());
        System.out.println("Ustanova: " + k.getUstanova());
        System.out.println("Datum zaposlenja: " + k.getDatumZaposlenja());
        System.out.println("Broj operacija: " + k.getBrojOperacija());

        System.out.println("ENDOKRINOLOG");
        System.out.println(e.getIme() + " " + e.getPrezime());
        System.out.println("Ustanova: " + e.getUstanova());
        System.out.println("Datum zaposlenja: " + e.getDatumZaposlenja());
        System.out.println("Prosecno vreme pregleda: " + e.getProsecnoVremePregleda());
    }
}
