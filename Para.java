import java.util.StringTokenizer;
 class Para{
	public static void main(String args[]){
	String input="A Travel Planner system helps users efficiently plan trips by managing itineraries, bookings, and budgets in a single platform";
	StringTokenizer mtoken=new StringTokenizer(input,",");
	int count=mtoken.countTokens();
	System.out.println(count);
	String[] str=new String[count];
	int i=0;
	while(mtoken.hasMoreTokens()){
		str[i++]=mtoken.nextToken();
	}
	int position=5 ;
String inputString="Planner";
if(position<count){
System.out.println(inputString.equals(str[position]));
}
else{
System.out.println("position should be less than "+count+" tokens");
}
}
}
