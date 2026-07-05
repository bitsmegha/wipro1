class Test{
	private int a,b;
	
	public Test(int x ,int y){
	this.a=x;this.b=y;
	}
	void add(Test a1,Test a2){
	this.a=a1.a+a2.a;
	this.b=a1.b+a2.b;
	}
		public String toString(){
	return this.a+""+this.b;
	}
}

class Test1{
public static void main(String args[]){
	

	Test1 ob1=new Test1(110,209);
	Test1 ob2=new Test1(210,987);
	Test1 ob3=new Test1();
	ob3.add(ob1,ob2);
	System.out.println(ob3);
}
}
	





