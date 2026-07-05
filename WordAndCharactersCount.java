/* print no. of words , no. of characters(alphabet, digits)*/

import java.util.Scanner;

class WordAndCharactersCount{

	public static void main(String args[]){

		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a String : ");

		String str = sc.nextLine();

		int len = str.length();
		
		int digitCount=0;
		int alphaCount=0;

		for(int i=0; i<len; i++){
			
			char c = str.charAt(i);
			if( (c>='A' && c<='Z') || (c>='a' && c<='z') ){
				alphaCount++;
			}

			else if(c>='0' && c<='9'){

				digitCount++;
			}

		}



		
		int wordCount = 0;

		for(int i=0; i<len; i++){
		
			if( (i==0 && str.charAt(i) != ' ') || (i>0 && str.charAt(i)!=' ' && str.charAt(i-1)==' ') ){

				wordCount++;
			}
			
		}


		System.out.println("No. of Alphabetic count : " + alphaCount);
		System.out.println("No. of Digts count : " + digitCount);
		System.out.println("No. of Words count : " + wordCount);
	}
}

