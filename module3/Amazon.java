package module3;
class M4
{
	private	int age=10;//updated to 90
	private double salary=4.8;//updating to 12.8
	
	public double getSalary()
	{
		return salary;
	}
	public void setSalary(double salary)
	{
		this.salary=salary;
	}
	public int getAge()
	{
		return age;
	}
	public void setAge(int age)
	{
		this.age=age;
	}
}
public class Amazon 
{
	public static void main(String[] args) 
	{
		M4 m1=new M4();
		m1.setAge(90);
		m1.setSalary(12.8);;
		System.out.println(m1.getAge());
		System.out.println(m1.getSalary());

	}
	
}
