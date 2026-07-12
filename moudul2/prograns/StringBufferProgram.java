package moudul2.prograns;
public class StringBufferProgram 
{
	public static void main(String[] args) 
	{
		StringBuffer s1=new StringBuffer("Automation");//heap Memory
		s1.append("Testing");
		System.out.println(s1);
		
		StringBuilder s2=new StringBuilder("Manual");//heap Memory
		s2.append("Testing");
		System.out.println(s2);
		
	}
}
