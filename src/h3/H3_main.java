package h3;

public class H3_main {
	
	public static void main(String[] args) {
		int max = 100;
		int fix = 90;
		int wartend = 20;
		boolean istVoll = true;
		
		while (max>fix && wartend>0) {
			fix++;
			wartend--;
		}
		if (max == fix) {
			istVoll = true;
		}
		else istVoll = false;
		
		System.out.println("Wert von max: " + max);
		System.out.println("Wert von fix: " + fix);
		System.out.println("Wert von wartend: " + wartend);
		System.out.println("Wert von istVoll: " + istVoll);
	}

	

}
