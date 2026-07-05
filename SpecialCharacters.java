/* display all Special Characters */

import java.util.Scanner;

class SpecialCharacters{

	public static void main(String args[]){

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter a string : ");
		
		String str = sc.nextLine();

		char[] c = str.toCharArray();

		String res = "";

		for(char ch : c){
			
			if( !((ch>='a' && ch<='z') ||
			   (ch>='A' && ch<='Z') ||
			   (ch>='0' && ch<='9') ||
			   (ch==' ')) ){
				
				res=res+ch;
			}
		}
		System.out.print("Special characters are : " +res);
	}
}