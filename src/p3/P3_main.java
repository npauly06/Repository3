package p3;

public class P3_main {
	public static void main(String[] args) {
		int a = -7;
		
		if (a<0) {
			a=a*-1;
			System.out.println("Der Betrag von a ist " +a);
		}
		
		else {
			System.out.println("Der Betrag von a ist " +a);
		}
		
		System.out.println("Das Quadrat von ist " +a*a);
		
		if (a % 2 == 0) {
			System.out.println("Die Zahl ist gerade.");
		}
		else { 
			System.out.println("Die Zahl ist ungerade");
		}
	}

}
