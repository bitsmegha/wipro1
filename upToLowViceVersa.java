/* convert the input string into combination of UPPERlowercase
		Example ABCDEfghij---------> abcdeFGHIJ

		*/

import java.util.Scanner;
class HardCode3{

	public static void main(String args[]){

		Scanner sc = new Scanner(System.in);
		String str = sc.nextLine();    /* reads 1st 1-word only were as nextLine() reads entire line*/

	
		char[] c = str.toCharArray();
		
		for(char ch : c){
		
			if(ch>='A' && ch<='Z'){	

				System.out.print((char)(ch+32));
			}
			
			else if(ch>='a' && ch<='z'){
				System.out.print((char)(ch-32));

			}


		}
	}
}