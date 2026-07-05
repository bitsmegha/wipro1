import java.util.StringTokenizer;
class Toke{
	public static void main(String args[]){
	String input="mnbvcxz,asdfghjk, qwertyu ,maggie";

	StringTokenizer mtoken=new StringTokenizer(input,",");
	//String s1=mtoken.nextToken();
	//String s2=mtoken.nextToken();
	//String s3=mtoken.nextToken();
	//String s4=mtoken.nextToken();

	int count=mtoken.countTokens();
	count++;
	String[] str=new String[count];
		int i=0;
	while(mtoken.hasMoreTokens()){
	str[i++]=mtoken.nextToken();
}
for(String s:str)


	System.out.println(s+" "+s.length());
}
}	