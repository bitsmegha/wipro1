public class Testob{
int x,y,z;
Testob(int a, int b){

	x=a;
	y=b;
	}
	Testob(Testob ob1,Testob ob2){
	x=ob1.x+ob2.x;
	y=ob1.y+ob2.y; 
}
	void add(){
		System.out.println("x="+x+" y="+y);
	}
	public static void main(String args[]){
		Testob ob1=new Testob(100,200);
		Testob ob2=new Testob(190,210);
		Testob ob3=new Testob(ob1,ob2);
		ob3.add();
	}
	}