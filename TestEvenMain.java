class TestEven{
	
	private int number;
	public TestEven(int number){
		this.number=number;
	
	}
	public int m1(){
		if(number%2==0)
			return 1;
		else
			return 0;

	}
	public boolean m2(){
		if(this.number%2==0){
			return true;
		}
		else{
			return false;
		 }
	}
	public String m3(){
		if (number%2==0)
	return "even";
		
 	else
	return "odd";
	

}
	public String toString(){
		return this.m1()+"\n"+this.m2()+"\n"+this.m3();
	}
}
		
	
public class TestEvenMain{
	
	public static void main(String args[]){
	TestEven ob=new TestEven(355);
	System.out.println(ob);
}
}

	
