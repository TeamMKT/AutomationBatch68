package moudul2.prograns;

import java.util.Enumeration;
import java.util.Vector;

public class VectorCLass 
{
	public static void main(String[] args) 
	{
		Vector<String> v1=new Vector<String>();
		v1.addElement("Shilpa");
		v1.addElement("Rahul");
		v1.addElement("Sharda");
		v1.addElement("Arjun");
		v1.addElement("Anu");
			System.out.println(v1);
			
		Enumeration<String> e1=	v1.elements();
		System.out.println("Forward Iteration using ENumeration");
		while(e1.hasMoreElements())
		{
			System.out.println(e1.nextElement());
		}
	}
}
