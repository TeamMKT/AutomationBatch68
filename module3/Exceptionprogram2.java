package module3;
public class Exceptionprogram2 
{
	public static void main(String[] args) throws NullPointerException,ArithmeticException
	{
		if(1>2345)
		{
		throw new NullPointerException();
		}
		else
		{
			throw new ArithmeticException("Infinity cant be stored in int");
		}
		
		}
}
