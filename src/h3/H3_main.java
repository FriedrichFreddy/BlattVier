package h3;

public class H3_main {
	public static void main(String[] args) {
		float celciusFloat = 14.2f;
		float fahrenheitFloat = 5.345f;
		double celciusDouble = 14.2;
		double fahrenheitDouble = 4.7834;
		
		fahrenheitFloat = celciusFloat * (9f/5f) + 32f;
		fahrenheitDouble = celciusDouble * (9.0/5.0) + 32.0;
		
		System.out.println("celciusFloat: " + celciusFloat);
		System.out.println("fahrenheitFloat: " + fahrenheitFloat);
		System.out.println("celciusDouble: " + celciusDouble);
		System.out.println("fahrenheitDouble: " + fahrenheitDouble);
	}
}
