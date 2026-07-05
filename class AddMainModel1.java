public class AddMainModel1{
	public static void main(String args[]){
	AddModel ob=new AddModel();
	ob.setNOne(100);
	ob.setNTwo(200);
	AddController ac=new AddController();
 	ob.add();
	System.out.println("a="+ob.getNOne());
	System.out.println("b="+ob.getNTwo());
	System.out.println("Sum="+ob.getR  esult());
	}
}
