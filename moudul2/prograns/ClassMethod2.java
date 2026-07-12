package moudul2.prograns;
import java.lang.Math;
final class ClassParent2
{
	 void login()   //This method is overridden-
	{
		System.out.println("Login using EMail id");
	}
}	
public class ClassMethod2 extends ClassParent2
{
	void loginToApp()
	{
		System.out.println("Login using Mobile No");
	//	super.login();//it will call your parent class method
	}
	public static void main(String[] args) 
	{
		ClassMethod2 c1=new ClassMethod2();
		c1.loginToApp();
		
	}
}
