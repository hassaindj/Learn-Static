package learn;

public class Learn {
	
	public static void main (String [] args) {
		
	String s1 = "  Hello ";
	String s2 = "hello";
	String s3 = "HELLO";
	String s4 = s1.trim()+" "+s3; 
	
	String s5 = "Hassain";

	String reversed = "";
	for (int i = s5.length()-1; i>=0; i--) {
		reversed=reversed+s5.charAt(i);		
	}
	
	String s6 = "Hassain6";
	String reversedF = "";
	for (int j = s6.length()-1; j>=0; j--) {
		reversedF=reversedF+s6.charAt(j);
	}
	
	int index = 4;
	char[] arr=s6.toCharArray();
	arr[index]=Character.toUpperCase(arr[index]);
	String result = new String(arr);
	
	String reversedB = new StringBuilder(s3).reverse().toString();
	
	for (int l=0; l<s6.length(); l++){
		 System.out.println(Character.toUpperCase(s6.charAt(l)));
	 }
	
	String s7 = "hassain6";
	
	String r="";
	 for (int k=0; k<s7.length(); k++) {
		 if(k%2==0) {
		 r=r+Character.toUpperCase(s7.charAt(k));
		 }
	 else {
		 r=r+Character.toLowerCase(s7.charAt(k));
	 }
	 }
	 
	
	 System.out.println(s1.length());
	 System.out.println(s1.trim());
	 System.out.println(s1.trim().toUpperCase());
	 System.out.println(s3.toLowerCase());
	 System.out.println(s1.toCharArray());
	 System.out.println(s4);
	 System.out.println(reversedB);
	 System.out.println(new StringBuilder(s3.toLowerCase()).reverse().toString());
	 System.out.println(reversed);
	 System.out.println(s5);
	 System.out.println(reversedF);
	 System.out.println(result);
	 System.out.println(r);
	
	}
	

}
