import java.util.*;

public class Verbose{
    public static void main(String[] args) {

        String str = "Video provides a powerful way to help you prove your point";
      

       

        
                       
        
         String s="";
        for (int i=0;i<str.length();i++){
		char ch=str.charAt(i);
		if(Character.isUpperCase()){
			s+=Character.toLowerCase();
		}
		else if(Character.isLowerCase()){
			s+=Character.toUpperCase();
		}
		else {
			s+=ch;
		}
	}
	System
}
}