package module1Programs;
public class LogicalOpeartor3 
{
	public static void main(String[] args) 
	{
		int P1age=70;
		int P2age=30;
		
		if(!(P1age>=18 || P2age<=45) || P1age==P2age)
		{
			/*(P1age>=18 || P2age<=45)=true || false
			 * true || false
			 * true
			 * false
			 */
			System.out.println("You can apply student visa to Bhutan");
		}
	
		
	}
}
