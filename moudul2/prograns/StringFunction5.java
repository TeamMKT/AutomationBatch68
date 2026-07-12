package moudul2.prograns;

public class StringFunction5 
{
	public static void main(String[] args) 
	{
		String a="automation";
	String b="Ram Kumar Tiwari";
		String c="auto";
		String d="My Name is Soma";
		String e="KV No 2, Bangalore Karnataka India";

		System.out.println(c.replace('a', 'A'));
		System.out.println(b.replace("Kumar", "Singh"));
		//Replace all capital letter
		System.out.println(d.replaceAll("[A-Z]", ""));

		//replace all lower letters
		System.out.println(d.replaceAll("[a-z]", ""));
		//replace all numeric values
		System.out.println(e.replaceAll("[0-9]", ""));

		
		
	}
}