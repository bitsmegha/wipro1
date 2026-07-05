class TestExample{
	private String s1,s2,s3;
	public TestExample()
	{
	s1="maggie";
	s2="hello";
	}
	void add(){
		s3=s1+s2;
	}
		@override
	public String toString(){
		return s1+" "+s2+"\n"+s3;
	}
}
class TestMain{
	public static void main(String[] ar){
		
	TestExample obj=new TestExample();
	obj.add();
	System.out.println(obj);
	}
}
