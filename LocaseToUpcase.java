/* convert Lowercase to Uppercase without in-bulit methods*/
import java.util.Scanner;
class HardCode2{


	public static void main(String args[]){

		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a Lowecase String : ");
		String str = sc.nextLine();

		char[] c = str.toCharArray();

		for(char ch : c){

			if(ch>='a' && ch<='z'){
			
				System.out.print((char)(ch-32));

			}
			
		
		}

	}
}