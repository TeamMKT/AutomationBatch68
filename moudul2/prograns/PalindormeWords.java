package moudul2.prograns;

public class PalindormeWords 
{
	public static void main(String[] args) 
	{
		String input="civic";
		String output="";
		
		for(int i=input.length()-1;i>=0;i--)
		{
			char c1=	input.charAt(i);
			output=output+c1;
				
		}
		System.out.println("This is your input->"+input);
		System.out.println("This is your output-"+output);
		
		
		if(input.equals(output))
		{
			System.out.println("Is its a Palindorme words");
		}
		else
		{
			System.out.println("It is not a Palindorme word");
		}

		
		
	}
}