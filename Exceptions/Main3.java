package Exceptions;

class OutOfStockException extends Exception{
	OutOfStockException(String msg){
		super(msg);
	}
}

class Products{
	int avlStock;
	Products(int avlStock){
		this.avlStock = avlStock;
	}
	
	void order(int amt) throws OutOfStockException{
		if(amt > avlStock) {
			throw new OutOfStockException("Quantity not avaliable");
		}
		int rem = avlStock-amt;
		System.out.println("Stock available.");
		System.out.println("Rem stock: "+rem);
	}
}

public class Main3 {
	public static void main(String[] args) {
		Products p = new Products(100);
		try {
			p.order(10);
		}catch(OutOfStockException e) {
			System.out.println(e.getMessage());
		}
	}
	
}
