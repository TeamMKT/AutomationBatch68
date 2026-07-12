package module1Programs;
import java.util.InputMismatchException;
import java.util.Scanner;
public class ScannerProgram 
{
	public static void main(String[] args) 
	{
		Scanner s1=new Scanner(System.in);
		String name=s1.next();
		int age=			s1.nextInt();
		byte a=			s1.nextByte();
		long h=				s1.nextLong();
		double j=				s1.nextDouble();
		float c=				s1.nextFloat();
		boolean k=				s1.nextBoolean();
		short m=				s1.nextShort();
	}
}
