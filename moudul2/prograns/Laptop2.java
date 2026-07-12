package moudul2.prograns;

public class Laptop2 {
	Laptop2() {
		this(4.6);
		System.out.println("Constructro 1");
	}

	Laptop2(double b) {
		this("Automation");
		System.out.println("Constructro 2");
	}

	Laptop2(String c) {
		this('X');
		System.out.println("Constructro 3");
	}

	Laptop2(char d) {
		System.out.println("Constructro 4");
	}

	public static void main(String[] args) {
		new Laptop2();

	}
}
