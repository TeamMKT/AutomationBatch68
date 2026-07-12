package moudul2.prograns;
class ClassParent3
{
	void login()   //This method is overridden-
	{
		System.out.println("Login using EMail id");
	}
}	
public class ClassMethod3 extends ClassParent3
{
	void login()
	{
		System.out.println("Login using Mobile No");
	}
	public static void main(String[] args) 
	{
		if(User is entering the mobile no)
		{
		ClassMethod3 c1=new ClassMethod3();
		c1.login();
		}
		else
		{
			ClassParent3 c1=new ClassParent3();
			c1.login();
		}
	}
}
