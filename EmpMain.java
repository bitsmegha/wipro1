class Employee{
	private int Id;
	public String Name;
 	public String Designation;

	public Employee(int id,String name,String designation){
		this.Id=id;
		this.Name=name;
		this.Designation=designation;
		}
	public String toString(){
		return"[ID: "+Id+" Name: "+Name+" Designation:"+Designation+"]";
	}
}
public class EmpMain{
	public static void main(String args[]){
		Employee e1=new Employee(101,"maggie","hr");
		Employee e2=new Employee(102,"dabba","manager");
		
		Employee e3=new Employee(103,"kushi","emp");
		

		System.out.println(e1);
		System.out.println(e2);
		System.out.println(e3);

}
}
