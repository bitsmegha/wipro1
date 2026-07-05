/* count the no. of sentences */

import java.util.Scanner;

class NoOfSentences{

	public static void main(String args[]){
	
		Scanner sc = new Scanner(System.in);

		String str = sc.nextLine();

		int sentenceCount=0;
		for(int i=; i<str.length(); i++){

			if(i==0 && str.charAt(i)!='.'){

				sentenceCount++;

			}

		}

		System.out.println("No. of sentences are : " + sentenceCount);
	}
}