package Interface;

public class CalciDriver {
	public static void main(String[] args) {
		
		Calci c = new Calci() {
			
			@Override
            public void add(int a, int b) {
                System.out.println("Sum: " + (a + b));
            }

            @Override
            public void printEvenNumbers(int a, int b) {
                System.out.println("Even numbers:");
                for (int i = a; i <= b; i++) {
                    if (i % 2 == 0) {
                        System.out.print(i + " ");
                    }
                }
            }
		};
		
		// calling methods
        c.add(5, 10);
        c.printEvenNumbers(1, 10);
	}
}
