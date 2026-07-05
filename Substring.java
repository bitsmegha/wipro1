class Substring{
	public static void main(String args[]){
	/*String s1="maggie";
			String s2="maggieWorld".substring(5);
		System.out.println(s2);*/




	String name="meghana divya kushi spandy";
	 String s=" ";
	 int length= 5;
	 int i=0;
	 for(i=1;i<length;i++){
	 int c=name.charAt(i);	
		if(c==' ')
		{

			break;
		}
		else{
			s=s+c;
			}
}
System.out.println(s);

}
}