package moudul2.prograns;
class Walmart            //grand Parent class
{
	Walmart(int a)
	{
		System.out.println("1st Constructor");
	}
}
class Amazon extends Walmart      //parent Class
{
	Amazon()
	{
		super(100);
		System.out.println("2nd Constructor");
	}
}
public class Flipkart extends Amazon    //Child CLass
{
	Flipkart(String a,char b)
	{
		super();
		System.out.println("3rd Constructor");
	}
	public static void main(String[] args) 
	{
		new Flipkart("Automation",'X');
		// new Amazon();//creating new object
		 //presense of super calling statement
	}
}
