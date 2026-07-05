/* print reverse of a String */

import java.util.Scanner;

class Rev_A_String{

	public static void main(String args[]){

		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a string : ");
		String str = sc.nextLine();

		int len = str.length();
		String reverse = "";
		
		for(int i=len-1; i>=0; i--){
			
			char c = str.charAt(i);
			reverse = reverse+c;
			
		}
		System.out.print("Reverse of a string is : " + reverse);

		
	}
}