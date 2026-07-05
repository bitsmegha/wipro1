class ReverseMainModel{
	public static void main(String args[]){
	ReverseModel ob=new ReverseModel();
	ob.setNum(12345);
	ReverseController rc=new ReverseController();
	rc.ReverseNumber(ob);
	System.out.println(ob.getRev());
}
}