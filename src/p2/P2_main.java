package p2;

public class P2_main {

	public static void main(String[] args) {
		
		int a = 3, b = 5, c = 6;
		int intResult;
		double x = 1.5, y = 2.3;
		double doubleResult;
		
		// Frage 1: Welcher Wert und welcher Typ hat der Ausdruck auf der rechten Seite des Zuweisungsoperators?
		// Antworten: (a) int -3; (b) int 1; (c) int 3; (d) int 1.0; (e) int 6.0; (f) double 13.0;
		// Frage 2: Ist die Zuweisung fehlerfrei (also ohne Kompilierfehler) möglich?
		// Antwort: Nein bei d und e gibt es fehler weil ein int rauskommt und kein double.
		
		intResult = c - a * 3;
		System.out.println(intResult);
		
		intResult = c / b;
		System.out.println(intResult);
		
		intResult = a + b / c;
		System.out.println(intResult);
		
		doubleResult = (double) c / b;   //Korregiert
		System.out.println(doubleResult);
		
		doubleResult = c + (double) a / b;   // Korregiert
		System.out.println(doubleResult);
		
		doubleResult = x + y * b;
		System.out.println(doubleResult);

	}

}
