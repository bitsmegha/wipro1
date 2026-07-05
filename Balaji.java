class Balaji{
	public static void main(String args[]){
	String str="Balaji institute technology";
int p1;
int p2;
	StringBuffer sb=new StringBuffer(str);
sb.insert(14,"of");
System.out.println(sb.toString());
sb.append("*****");
System.out.println(sb);
/*System.out.println(sb.reverse());*/
sb.replace(12,13,"maggie");
System.out.println(sb);
sb.delete(1,4);
System.out.println(sb);
}
}