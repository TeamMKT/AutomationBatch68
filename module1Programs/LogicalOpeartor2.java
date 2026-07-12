package module1Programs;
public class LogicalOpeartor2 
{
	public static void main(String[] args) 
	{
		int P1age=70;
		int P2age=30;
		
		if(!(P1age>=18 || P2age<=45))//true
		{
			/*
			 * 		if(!(P1age>=18 || P2age<=45))
			 * 				false || true
								true
								false
			 */
			System.out.println("You can apply student visa to Bhutan");
		}
		else
		{
			System.out.println("You can't apply student visa to Bhutan");
		}
		
		
	}
}
