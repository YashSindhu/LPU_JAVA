package Loops;


public class MultiplicationTables {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		for(int table = 3; table <= 5; table++) {
            System.out.println("Table of " + table + ":");
            for(int i = 1; i <= 10; i++) {
                System.out.println(table + " x " + i + " = " + (table * i));
            }
            System.out.println();
		}

	}

}
