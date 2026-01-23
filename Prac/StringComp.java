package Prac;

//There are two string arrays with inputs like str1 = {ae, cd, op},
//str2= {aq, yd, lh}, compare each string of str1 according to their index number
//with str2 corresponding index number and count the total number of similar characters


public class StringComp {
	public static void main(String[] args) {
		String[] s1 = {"ae","cd","op"};
		String[] s2 = {"aq","yd","lh"};
		int count = 0;
		for(int i = 0; i< s1.length;i++) {
			String s11 = s1[i];
			String s21 = s2[i];
			
			for(int j = 0; j< s11.length() && j < s21.length();j++) {
				if(s11.charAt(j) == s21.charAt(j)) {
					count++;
				}
			}
		}
		System.out.println("Total similar character: "+count);
	}
}
