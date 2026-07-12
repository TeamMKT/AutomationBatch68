package module3;
public class ThisKeyword 
{
	int stud_id;//Instance Varibale
	double pocketMoney;;//Instance Varibale
	String royalname;;//Instance Varibale
	void empDetails(int empId,double salary,String name)//Local varibale
	{
		this.stud_id=empId;
		this.pocketMoney=salary;
		this.royalname=name;
	}
	public static void main(String[] args) 
	{
		ThisKeyword t=new ThisKeyword();
		t.empDetails(110, 123.21, "Sagar");
		System.out.println(t.stud_id);
		System.out.println(t.pocketMoney);
		System.out.println(t.royalname);

	}
}
