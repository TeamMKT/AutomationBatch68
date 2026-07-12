package module1Programs;
public class MotorBike2 
{
	
	 MotorBike2() //Constrcutor
	 {
			System.out.println("Constructor Method 1");	
	 }
	 MotorBike2(int a,double b,boolean c,String d) //Constrcutor
	 {
			System.out.println("Constructor Method 2");	
	 }
	 MotorBike2(double a,double b,double c,int d) //Constrcutor
	 {
			System.out.println("Constructor Method 3");	
	 }
	
	public static void main(String[] args) 
	{
		new MotorBike2();
		new MotorBike2(100,2.2,true,"Automation");
		new MotorBike2(100.2,1.1,2.3,100);

	}
}
