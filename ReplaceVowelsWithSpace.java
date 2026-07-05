/* replace all vowels with spaces */

import java.util.Scanner;

class ReplaceVowelsWithSpace{

	public static void main(String args[]){

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter a String :  ");
		String str = sc.nextLine();

		char[] c = str.toCharArray();
		
		String space = " ";
		
		for(char ch : c){

			if(ch=='a' || ch=='A' || ch=='e' || ch=='E' || ch=='i' || ch=='I' || ch=='o' || ch=='O' || ch=='u' || ch=='U' ){
				
				System.out.print(space);
				
			}
			
			else{

				System.out.print(ch);

			}
		}
		
		
		
	}
}