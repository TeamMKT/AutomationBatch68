package moudul2.prograns;
public class CountAlpha 
{
	static int countOfAlpha=0;
	static int countOfNumeric=0;
	static int countOfSpace=0;

	public static void main(String[] args) 
	{
		String a="k v no 2 *&^%$";
			
		char [] c1=	a.toCharArray();
		
		for(int i=0;i<c1.length;i++)
		{
		boolean b1=Character.isAlphabetic(c1[i]);
	//	System.out.println(b1);
		if(b1==true)
		{
			countOfAlpha++;
		}
		
		
		
		boolean b2=Character.isDigit(c1[i]);
		//System.out.println(b2);
		if(b2==true)
		{
			countOfNumeric++;
		}
		
		boolean b3=Character.isWhitespace(c1[i]);
	//	System.out.println(b3);
		if(b3==true)
		{
			countOfSpace++;
		}
		}
		
		System.out.println("Count of alpha is -> "+countOfAlpha);
		System.out.println("Count of Numeric is->"+countOfNumeric);
		System.out.println("Count of Space is -> "+countOfSpace);

		int countOfSpecial=a.length()-(countOfAlpha+countOfNumeric+countOfSpace);
		System.out.println("Count of Special Character is -> "+countOfSpecial);

	}
}
