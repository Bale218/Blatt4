package p3;

public class P3_main {

	public static void main(String[] args) {
		
		
		boolean x = true;
		boolean y = true;
		
		
		boolean A = (x && !y) || (!x);
		System.out.println(A);
		
		boolean b = x || true;
		System.out.println(b);

	}
	// TAbelle 1 all true
	// 2 alle True
	// 3 alle false
	// false true true true 

}
