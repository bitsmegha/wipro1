class AddModel{
	private int nOne,nTwo,result;

	public int getNOne(){
	return this.nOne;
	}

	public void setNOne(int n){
	this.nOne=n;
	}

	public int getNTwo(){
	return this.nTwo;
	}
	
	public void setNTwo(int n){
	this.nTwo=n;
	}

	
	public int getResult(){
	return this.result;
	}
	
	public void setResult(int n){
	this.result=n;
	}
	public void add(){
		this.setResult(this.getNOne()+this.getNTwo());
	}
}
public class AddMainModel{
	public static void main(String args[]){
	AddModel ob=new AddModel();
	ob.setNOne(100);
	ob.setNTwo(200);
 	ob.add();
	System.out.println("a="+ob.getNOne());
	System.out.println("b="+ob.getNTwo());
	System.out.println("Sum="+ob.getR  esult());
	}
}
