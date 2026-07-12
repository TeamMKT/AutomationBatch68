package moudul2.prograns;
import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;
public class ArrayProblem2 
{
	public static void main(String[] args) 
	{
		try {
		Scanner s1=new Scanner(System.in);
		System.out.println("Please enter the size of Array:");
		int [] rollno=new int[s1.nextInt()];
		for(int i=0;i<rollno.length;i++)
		{
			System.out.println("Please Enter The Value at Index->"+i);
		rollno[i]=s1.nextInt();
		}
			System.out.println("Answer is:=>");
			System.out.println(Arrays.toString(rollno));
			s1.close();
		}
		catch(NegativeArraySizeException n1)
		{
			System.out.println("Hanlsed the exception");
			Scanner s1=new Scanner(System.in);
			System.out.println("Please enter the size of Array:");
			int [] rollno=new int[s1.nextInt()];
			for(int i=0;i<rollno.length;i++)
			{
				System.out.println("Please Enter The Value at Index->"+i);
			rollno[i]=s1.nextInt();
			}
				System.out.println("Answer is:=>");
				System.out.println(Arrays.toString(rollno));
				s1.close();
		}
		
		catch(InputMismatchException n1)
		{
			System.out.println("Hanlsed the exception");
			Scanner s1=new Scanner(System.in);
			System.out.println("Please enter the size of Array as int only:");
			int [] rollno=new int[s1.nextInt()];
			for(int i=0;i<rollno.length;i++)
			{
				System.out.println("Please Enter The Value at Index->"+i);
			rollno[i]=s1.nextInt();
			}
				System.out.println("Answer is:=>");
				System.out.println(Arrays.toString(rollno));
				s1.close();
		}
	}
}
