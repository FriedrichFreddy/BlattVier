package h2;

public class H2_main {
	public static void main(String[] args) {
		boolean x = false;
		boolean y = true;
		boolean a = false;
		boolean b = true;
		boolean c = true;
		int input = 10;
		switch (input) {
		case 0:
			x = false;
			y = false;
			a = false;
			b = false;
			c = true;
			break;
		case 1:
			x = false;
			y = true;
			a = false;
			b = true;
			c = false;
			break;
		case 10:
			x = true;
			y = false;
			a = false;
			b = true;
			c = true;
			break;
		case 11:
			x = true;
			y = true;
			a = true;
			b = true;
			c = false;
			break;
		}
		System.out.println("x: " + x);
		System.out.println("y: " + y);
		System.out.println("a: " + a);
		System.out.println("b: " + b);
		System.out.println("c: " + c);
	}
}
