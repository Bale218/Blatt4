package p1;

public class P1_main {

	public static void main(String[] args) {
	
		int stockwerk = 3;
		
		switch (stockwerk)
		{
			
		case 3:
			System.out.println("Kinderkleidung");
			
		case 2:
			System.out.println("Herrenkleidung");
			
		case 1:
			System.out.println("Damenkleidung");
			
		case 0:
			System.out.println("Angebote");
		break;
			
		
		case -1:
			System.out.println("Parkhaus");
		break;
		
		
		default:
			System.out.println("unbekannt");
		
		}
		
	}

}
