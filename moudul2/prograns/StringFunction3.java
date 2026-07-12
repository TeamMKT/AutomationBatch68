package moudul2.prograns;

public class StringFunction3 
{
	public static void main(String[] args) 
	{
		String a="automation";
		
		System.out.println(a.substring(2));
		//from this index till last index will be my answer
		
		System.out.println(a.substring(0, 3));
		//from start index till last index-1
		
		
		String b="Ram Kumar Tiwari";
		String name=b.substring(0, 3);
			String mname=b.substring(4, 9);	
		String lastName=b.substring(b.length()-6);//16-6=10
		System.out.println(name);
		System.out.println(mname);
		System.out.println(lastName);
	}
}