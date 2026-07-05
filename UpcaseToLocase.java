/* convert Uppercase to Lowercase without in-bulit methods*/
import java.util.Scanner;
class HardCode1{


	public static void main(String args[]){

		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a Uppercase String : ");
		String str = sc.nextLine();

		char[] c = str.toCharArray();

		for(char ch : c){

			if(ch>='A' && ch<='Z'){
			
				System.out.print("U to L : " + (char)(ch+32));

			}

		}

	}
}