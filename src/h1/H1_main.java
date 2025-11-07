package h1;

public class H1_main {
	
	public static void main(String[] args) {
		double guthaben = -100;
		double monEingang = 20;
		int rating = -2;
		boolean warnhinweis = false;
		boolean negativ = true;
		
		double BetragGuthaben;
		double BetragmonEingang;
		
		if (guthaben<0) BetragGuthaben = guthaben*-1;
		else BetragGuthaben = guthaben;
		
		if (monEingang<0) BetragmonEingang = monEingang*-1;
		else BetragmonEingang = monEingang;
		
		if (guthaben<0) negativ = true;
		else negativ = false;
		
		if (guthaben>0) rating = rating+3;
		
		if (guthaben==0) rating = rating+2;
		
		if (guthaben<0 && BetragmonEingang>=BetragGuthaben) rating = rating+1;
		
		if (guthaben<0 && BetragmonEingang<BetragGuthaben) rating = rating-1;
		
		if (guthaben<0 && BetragmonEingang<BetragGuthaben && rating<0) warnhinweis = true;
		else warnhinweis = false;
	    
		
		System.out.println("Wert von Guthaben: " + guthaben);
		System.out.println("Wert von Geldeingang: " + monEingang);
		System.out.println("Wert von rating: " + rating);
		System.out.println("Wert von Warnhinweis: " + warnhinweis);
		System.out.println("Wert von negativ: " + negativ);
		
	}

}
