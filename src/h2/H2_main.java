package h2;

public class H2_main {

	public static void main(String[] args) {
		
		boolean x = false;
		boolean y = false;
		boolean a = false;
		boolean b = false;
		boolean c = false;
		int input = 10;
		
		// E1 x ist wahr.
		// E2 y ist wahr.
		// E3 die Werte von x und y sind unterschiedlich.
		
		// für x
		if (input == 10 || input == 11)
		{
			
			x = true;
			
		}
		else 
		{
			
			x = false;
			
		}
		
		
		// für y
		if (input == 11 || input == 1)
		{
			
			y = true;
			
		}
		else 
		{
			
			y = false;
			
		}
		
		
		//für a
		if (x == true && y == true)
		{
			
			a = true;
			
		}
		else 
		{
			
			a = false;
			
		}
		
		//für b
			if (x == true || x != y)
			{
				
				b = true;
				
			}
			else
			{
				
				b = false;
				
			}
			
			
			//für c
			if (x == true && y == false)
			{
				
				c = true;
				
			}
			else if (x == false && y == false)
			{
				
				c = true;
				
			}
			else
			{
				
				c = false;
				
			}
	
		}
	}


