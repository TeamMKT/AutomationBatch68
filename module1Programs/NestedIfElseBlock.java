package module1Programs;

public class NestedIfElseBlock {
	public static void main(String[] args) {
		int a = 10;
		int b = 20;
		char gender='M';
		if (gender == 'M') //true
		{
			System.out.println("Statement 1");
			if (a < b)//true 
			{
				System.out.println("Statement 2");
			} else 
			{
				System.out.println("Statement 3");
			}
		} 
		else {
			System.out.println("Statement 4");
		}

	}
}
