	package moudul2.prograns;
	public class StringBufferProgram2 
	{
		public static void main(String[] args) 
		{
	
			StringBuilder s2=new StringBuilder("Manual");//heap Memory
			s2.append(" Testing");
			
			
			s2.insert(6, " API");
			System.out.println(s2);
	
			s2.replace(0, 6, "Automation");
			System.out.println(s2);
			
			s2.delete(0, 11);
			System.out.println(s2);
			
			System.out.println(s2.substring(0, 3));
			
			StringBuilder s3=new StringBuilder("AUtomation");//heap Memory
	
			s3.reverse();
			System.out.println(s3);
			
			
		}
	}
