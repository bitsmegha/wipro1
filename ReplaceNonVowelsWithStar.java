/* replace non-vowels with '*' */

import java.util.Scanner;

class ReplaceNonVowelsWithStar{

	public static void main(String args[]){

		Scanner sc = new Scanner(System.in);

		String str = sc.nextLine();

		String star ="";

		for(int i=0; i<str.length(); i++){
	
			char c = str.charAt(i);
			if(    !(c=='a' || c=='A' || 
				c=='e' || c=='E' || 
				c=='i' || c=='I' || 
				c=='o' || c=='O' || 
				c=='u' || c=='U')    ){

				star=star+'*';

			}

		}


		System.out.print(star);
	}
}