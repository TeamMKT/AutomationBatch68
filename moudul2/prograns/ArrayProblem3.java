package moudul2.prograns;
//WAP to copy one array into another array 
import java.util.Arrays;
import java.util.Scanner;
public class ArrayProblem3 
{
	public static void main(String[] args) 
	{
		int [] rollno=new int[3];
		rollno[0]=10;
		rollno[1]=42;
		rollno[2]=5;
		
		int [] B=new int[rollno.length];
		
		for(int i=0;i<rollno.length;i++)
		{
		B[i]=rollno[i];
	
		}
			System.out.println("Input Array=> "+Arrays.toString(rollno));
			System.out.println("Output Array=> "+Arrays.toString(B));
	if(Arrays.equals(rollno, B))
	{
		System.out.println("Yes, they are Equal");
	}
	else
	{
		System.out.println("NO, they are NOT Equal");
	}
	
	}
}
