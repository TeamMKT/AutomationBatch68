package module1Programs;
public class MotorBike 
{
	
	 MotorBike() //Constrcutor
	 {
			System.out.println("Constructor Method 1");	
	 }
	 MotorBike(int a) //Constrcutor
	 {
			System.out.println("Constructor Method 2");	
	 }
	 MotorBike(double a) //Constrcutor
	 {
			System.out.println("Constructor Method 3");	
	 }
	 MotorBike(char a) //Constrcutor
	 {
			System.out.println("Constructor Method 4");	
	 }
	 MotorBike(boolean a) //Constrcutor
	 {
			System.out.println("Constructor Method 5");	
	 }
	 MotorBike(String a) //Constrcutor
	 {
			System.out.println("Constructor Method 6");	
	 }
	public static void main(String[] args) 
	{
		MotorBike m1=new MotorBike();
		MotorBike m2=new MotorBike(100);
		MotorBike m3=new MotorBike(100.2);
		MotorBike m4=new MotorBike('D');
		MotorBike m5=new MotorBike(true);
		MotorBike m6=new MotorBike("Hello");

	}
}
