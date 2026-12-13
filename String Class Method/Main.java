package allquestion;

public class Main2 {
	public static void main(String[] args) {
		String str1="  hello  ";
		String str2="purva";
		
		System.out.println(str1.length());
		int result=str1.compareTo(str2); 
		//compareTo() compares two strings lexicographically (dictionary/alphabetical order).
//		It compares the first different characters:
//			- h has ASCII value 104.
//			- p has ASCII value 112.
//			Result = 104 - 112 = -8
		System.out.println(result);
		System.out.println(str1.concat(str2));
		System.out.println(str1.trim());   //remove unwanted spaces from the beginning and end
		System.out.println(str1.replace("l", "p"));
		int num=100;
		String str= String.valueOf(num); //soo 100 become "100" /The value looks the same, but the data type is different.
		System.out.println(str);
	}

}
