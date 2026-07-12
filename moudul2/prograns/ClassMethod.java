package moudul2.prograns;
class ClassParent
{
	void login()   //This method is overridden-
	{
		System.out.println("Login using EMail id");
	}
}	
public class ClassMethod extends ClassParent
{
	void login()
	{
		System.out.println("Login using Mobile No");
	}
	public static void main(String[] args) 
	{
		ClassMethod c1=new ClassMethod();
		c1.login();
		
	}
}
